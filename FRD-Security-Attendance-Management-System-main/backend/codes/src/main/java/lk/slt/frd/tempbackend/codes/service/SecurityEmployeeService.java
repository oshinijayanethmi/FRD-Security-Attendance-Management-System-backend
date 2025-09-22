package lk.slt.frd.tempbackend.codes.service;

import lk.slt.frd.tempbackend.codes.model.Company;
import lk.slt.frd.tempbackend.codes.model.InternalUser;
import lk.slt.frd.tempbackend.codes.model.SecurityEmployee;
import lk.slt.frd.tempbackend.codes.model.SystemUser;
import lk.slt.frd.tempbackend.codes.repository.CompanyRepository;
import lk.slt.frd.tempbackend.codes.repository.InternalUserRepository;
import lk.slt.frd.tempbackend.codes.repository.SecurityEmployeeRepository;
import lk.slt.frd.tempbackend.codes.repository.SystemUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SecurityEmployeeService {
    @Autowired
    private SystemUserRepository systemUserRepository;

    @Autowired
    private SecurityEmployeeRepository securityEmployeeRepository;

    public List<String> getSecurityOfficerNames(String username) {
        // Step 1: Find userno from systemuser table
        SystemUser user = systemUserRepository.findByUserName(username);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        Long userno = user.getUserno();

        // Step 2: Find security officers where supervisor_id = userno
        //List<SecurityEmployee> securityEmployees = securityEmployeeRepository.findBySupervisorId(userno);

        // Step 2: Fetch only security officer names where supervisor_id = userno
        return securityEmployeeRepository.findSecurityOfficerNamesBySupervisorId(userno);


        // Step 3: Extract names and return
        //return securityEmployees.stream().map(SecurityEmployee::getName).toList();
    }

    public List<SecurityEmployee> getAllSecurityEmployees() {
        return securityEmployeeRepository.findAll();
    }

    @Autowired
    private InternalUserRepository internalUserRepository;

    @Autowired
    private CompanyRepository companyRepository;

    public List<InternalUser> getSupervisors() {
        return internalUserRepository.findByUserLevel(String.valueOf(2)); // Get supervisors with user level 2
    }

    public List<Company> getCompanies() {
        return companyRepository.findAll(); // Get all companies
    }

    public SecurityEmployee addSecurityEmployee(String name, String empId, String contactNumber, String address, String supervisorName, String companyName) {
        // Log supervisor search parameters
        System.out.println("Searching for supervisor with name: " + supervisorName);

        // Fetch the list of supervisors based on the supervisor name and user level
        List<InternalUser> supervisors = internalUserRepository.findByNameAndUserLevel(supervisorName, String.valueOf(2));

        // Log the number of supervisors found
        System.out.println("Found supervisors: " + supervisors.size());

        // Ensure there is at least one supervisor found
        if (supervisors.isEmpty()) {
            throw new RuntimeException("Supervisor not found for name: " + supervisorName);
        }

        // Get the first supervisor (You can modify this logic if needed)
        InternalUser supervisor = supervisors.get(0);

        // Fetch the company by its name
        Company company = companyRepository.findByComName(companyName)
                .orElseThrow(() -> new RuntimeException("Company not found: " + companyName));

        // Create the SecurityEmployee object and set the necessary fields
        SecurityEmployee securityEmployee = new SecurityEmployee();
        securityEmployee.setName(name);
        securityEmployee.setEmpId(empId);
        securityEmployee.setContactNumber(contactNumber);
        securityEmployee.setAddress(address);
        securityEmployee.setSupervisor(supervisor); // Set the supervisor
        securityEmployee.setCompany(company); // Set the company

        // Save the new security employee in the repository and return the saved object
        return securityEmployeeRepository.save(securityEmployee);
    }



}
