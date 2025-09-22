package lk.slt.frd.tempbackend.codes.controller;

import lk.slt.frd.tempbackend.codes.service.CompanyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/companyuser")
@CrossOrigin("*")
public class CompanyUserController {
    @Autowired
    private CompanyUserService companyUserService;

    @PostMapping("/company-users")
    public String addCompanyUser(@RequestBody Map<String, String> payload) {
        companyUserService.addCompanyUser(
                payload.get("comuserName"),
                payload.get("comUserContact"),
                payload.get("companyName"),
                payload.get("comUserDesignation"),
                payload.get("comUserEmail"),
                payload.get("tempPassword")
        );
        return "Company user added successfully!";
    }
}
