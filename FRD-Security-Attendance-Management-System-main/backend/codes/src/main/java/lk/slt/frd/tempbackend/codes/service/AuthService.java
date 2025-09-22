package lk.slt.frd.tempbackend.codes.service;

import lk.slt.frd.tempbackend.codes.model.SystemUser;
import lk.slt.frd.tempbackend.codes.repository.SystemUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private SystemUserRepository systemUserRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String authenticateUser(String username, String password) {
        Optional<SystemUser> userOptional = Optional.ofNullable(systemUserRepository.findByUserName(username));

        if (userOptional.isPresent()) {
            SystemUser user = userOptional.get();

            // Verify hashed password
            if (passwordEncoder.matches(password, user.getUserpw())) {
                // Redirect based on user ID
                return switch (user.getUserid().intValue()) {
                    case 1 -> "redirect:/";
                    case 2 -> "redirect:/petrolleaderdashboard";
                    case 3 -> "redirect:/companydashboard";
                    case 4 -> "redirect:/securitymanagerdashboard";
                    default -> "error";
                };
            }
        }
        return "error"; // Username or password incorrect
    }
}
