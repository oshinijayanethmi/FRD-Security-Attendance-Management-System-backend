package lk.slt.frd.tempbackend.codes.controller;

import lk.slt.frd.tempbackend.codes.model.InternalUser;
import lk.slt.frd.tempbackend.codes.service.InternalUserService;
import lk.slt.frd.tempbackend.codes.repository.InternalUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/internal-users")
@CrossOrigin(origins = "*") // Allow frontend access
public class InternalUserController {

    private final InternalUserService internalUserService;

    @Autowired
    public InternalUserController(InternalUserService internalUserService) {
        this.internalUserService = internalUserService;
    }

    @PostMapping
    public ResponseEntity<String> createInternalUser(@RequestParam String name,
                                                     @RequestParam String employeeNumber,
                                                     @RequestParam String userLevel,
                                                     @RequestParam String tempPassword) {
        try {
            internalUserService.addInternalUser(name, employeeNumber, userLevel, tempPassword);
            return ResponseEntity.ok("Internal User added successfully!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }





}