package lk.slt.frd.tempbackend.codes.controller;

import lk.slt.frd.tempbackend.codes.model.UserRole;
import lk.slt.frd.tempbackend.codes.service.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userlevels")
@CrossOrigin(origins = "*")
public class UserRoleController {

    @Autowired
    private UserRoleService userRoleService;

    // Get all user levels
    @GetMapping
    public List<UserRole> getUserLevels() {
        return userRoleService.getAllUserLevels();
    }

    // Add a new user level
    @PostMapping
    public UserRole addUserLevel(@RequestBody UserRole userRole) {
        return userRoleService.addUserLevel(userRole.getUserLevel());
    }

    // Delete a user level
    @DeleteMapping("/{levelName}")
    public boolean deleteUserLevel(@PathVariable String levelName) {
        return userRoleService.deleteUserLevel(levelName);
    }
}


