package lk.slt.frd.tempbackend.codes.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lk.slt.frd.tempbackend.codes.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpServletRequest request) {

        HttpSession session = request.getSession();
        session.setAttribute("username", username);

        return authService.authenticateUser(username, password);
    }

    @GetMapping("/user")
    public String getSessionUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false); // Get existing session, don't create a new one
        if (session != null && session.getAttribute("username") != null) {
            return (String) session.getAttribute("username");
        }
        return "No user logged in";
    }


}



