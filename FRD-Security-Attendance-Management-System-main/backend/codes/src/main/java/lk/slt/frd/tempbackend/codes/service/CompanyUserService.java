package lk.slt.frd.tempbackend.codes.service;

import lk.slt.frd.tempbackend.codes.model.*;
import lk.slt.frd.tempbackend.codes.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CompanyUserService {
    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private CompanyUserRepository companyUserRepository;

    @Autowired
    private SystemUserRepository systemUserRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public void addCompanyUser(String name, String contactNumber, String companyName, String designation, String email, String tempPassword) {
        // Get Company by Name
        Optional<Company> companyOpt = companyRepository.findByComName(companyName);
        if (companyOpt.isEmpty()) {
            throw new RuntimeException("Company not found!");
        }
        Company company = companyOpt.get();

        // Extract username from email
        String userName = email.split("@")[0];

        // Get "Company User" Role ID
        Optional<UserRole> roleOpt = userRoleRepository.findByUserLevel("Company User");
        if (roleOpt.isEmpty()) {
            throw new RuntimeException("User Role 'Company User' not found!");
        }
        Long userRoleId = roleOpt.get().getId();

        // Hash the password
        String hashedPassword = passwordEncoder.encode(tempPassword);

        // Insert into CompanyUser Table
        CompanyUser companyUser = new CompanyUser();
        companyUser.setName(name);
        companyUser.setContactNumber(contactNumber);
        companyUser.setCompany(company);
        companyUser.setDesignation(designation);
        companyUser.setEmail(email);
        companyUserRepository.save(companyUser);

        // Insert into SystemUser Table
        SystemUser systemUser = new SystemUser();
        systemUser.setUserName(userName);
        systemUser.setUserid(userRoleId);
        systemUser.setUserpw(hashedPassword);
        systemUserRepository.save(systemUser);
    }
}


