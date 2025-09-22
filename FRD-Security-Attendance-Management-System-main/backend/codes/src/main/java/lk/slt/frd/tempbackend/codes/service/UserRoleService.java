package lk.slt.frd.tempbackend.codes.service;

import lk.slt.frd.tempbackend.codes.model.UserRole;
import lk.slt.frd.tempbackend.codes.repository.UserRoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserRoleService {

    @Autowired
    private UserRoleRepository userRoleRepository;

    // Get all user levels
    public List<UserRole> getAllUserLevels() {
        return userRoleRepository.findAll();
    }

    // Add a new user level
    public UserRole addUserLevel(String levelName) {
        UserRole userRole = new UserRole(levelName);
        return userRoleRepository.save(userRole);
    }

    // Delete a user level
    public boolean deleteUserLevel(String levelName) {
        Optional<UserRole> userRole = userRoleRepository.findByUserLevel(levelName);
        if (userRole.isPresent()) {
            userRoleRepository.delete(userRole.get());
            return true;
        }else {
            return false;
        }

    }
}


