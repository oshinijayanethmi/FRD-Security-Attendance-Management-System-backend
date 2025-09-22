package lk.slt.frd.tempbackend.codes.controller;

import lk.slt.frd.tempbackend.codes.model.Company;
import lk.slt.frd.tempbackend.codes.service.CompanyService;
import lk.slt.frd.tempbackend.codes.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/companies")
@CrossOrigin(origins = "*") // Ensure CORS is enabled for React
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @Autowired
    private CompanyRepository companyRepository;

    @PostMapping
    public ResponseEntity<?> addCompany(@RequestBody Company company) {
        try {
            System.out.println("Received request: " + company); // Debug log
            Company savedCompany = companyService.saveCompany(company);
            return ResponseEntity.ok(savedCompany);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Failed to add company: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @GetMapping
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
}
