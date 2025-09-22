package lk.slt.frd.tempbackend.codes.controller;

import lk.slt.frd.tempbackend.codes.model.SecurityEmployee;
import lk.slt.frd.tempbackend.codes.service.SecurityEmployeeService;
import lk.slt.frd.tempbackend.codes.model.Company;
import lk.slt.frd.tempbackend.codes.model.InternalUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/security-officer")
@CrossOrigin(origins = "*")
public class SecurityEmployeeController {

    @Autowired
    private SecurityEmployeeService securityEmployeeService;

    @GetMapping("/officers")
    public List<String> getSecurityOfficers(@RequestParam String username) {
        return securityEmployeeService.getSecurityOfficerNames(username);
    }

    @GetMapping("/{username}")
    public List<String> getSecurityOfficerNames(@PathVariable String username) {
        return securityEmployeeService.getSecurityOfficerNames(username);
    }

    @GetMapping
    public List<SecurityEmployee> getAllSecurityEmployees() {
        return securityEmployeeService.getAllSecurityEmployees();
    }

    // Endpoint to get the list of supervisors
    @GetMapping("/supervisors")
    public List<InternalUser> getSupervisors() {
        return securityEmployeeService.getSupervisors();
    }

    // Endpoint to get the list of companies
    @GetMapping("/companies")
    public List<Company> getCompanies() {
        return securityEmployeeService.getCompanies();
    }

    // Endpoint to add a security employee
    @PostMapping("/add")
    public SecurityEmployee addSecurityEmployee(@RequestBody SecurityEmployeeRequest request) {
        // Log the incoming request parameters for debugging
        System.out.println("Received request to add security employee: " +
                "name=" + request.getName() +
                ", empId=" + request.getEmpId() +
                ", contactNumber=" + request.getContactNumber() +
                ", address=" + request.getAddress() +
                ", supervisorName=" + request.getSupervisorName() +
                ", companyName=" + request.getCompanyName());

        return securityEmployeeService.addSecurityEmployee(
                request.getName(),
                request.getEmpId(),
                request.getContactNumber(),
                request.getAddress(),
                request.getSupervisorName(),
                request.getCompanyName()
        );
    }
}

// DTO class for SecurityEmployee request
class SecurityEmployeeRequest {
    private String name;
    private String empId;
    private String contactNumber;
    private String address;
    private String supervisorName;
    private String companyName;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSupervisorName() {
        return supervisorName;
    }

    public void setSupervisorName(String supervisorName) {
        this.supervisorName = supervisorName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
