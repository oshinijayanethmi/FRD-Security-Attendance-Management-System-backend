package lk.slt.frd.tempbackend.codes.service;

import lk.slt.frd.tempbackend.codes.model.*;
import lk.slt.frd.tempbackend.codes.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;

@Service
public class InternalUserService {

    @Autowired
    private InternalUserRepository internalUserRepository;

    public List<InternalUser> findSupervisors() {
        return internalUserRepository.findByUserLevel(String.valueOf(2));
    }

    public InternalUser saveInternalUser(InternalUser internalUser) {
        return internalUserRepository.save(internalUser);
    }

    @Autowired
    private SystemUserRepository systemUserRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Transactional
    public void addInternalUser(String name, String employeeNumber, String userLevel, String tempPassword){
        try {
            // Validate tempPassword
            if (tempPassword == null || tempPassword.trim().isEmpty()) {
                throw new RuntimeException("Password cannot be null or empty!");
            }

            // Get User Role ID
            UserRole userRole = userRoleRepository.findByUserLevel(userLevel)
                    .orElseThrow(() -> new RuntimeException("User Role Not Found..!"));

            Long userRoleId = userRole.getId();

            // Insert into InternalUser Table
            InternalUser internalUser = new InternalUser();
            internalUser.setName(name);
            internalUser.setEmployeeNumber(employeeNumber);
            internalUser.setUserLevel(String.valueOf(userRoleId));

            // Ensure tempPassword is set

            internalUserRepository.save(internalUser);

            SystemUser internal = new SystemUser();
            // Set employeeNumber as userName
            internal.setUserName(employeeNumber);

            // Find user role by userLevel
            UserRole role = userRoleRepository.findByUserLevel(userLevel)
                    .orElseThrow(() -> new RuntimeException("User level not found: " + userLevel));

            internal.setUserid(role.getId());

            // Hash password and set it
            internal.setUserpw(passwordEncoder.encode(tempPassword));

            systemUserRepository.save(internal);

        } catch (Exception e) {
            throw new RuntimeException("Error inserting user data: " + e.getMessage(), e);
        }
    }


}
