//SecurityCofig

package lk.slt.frd.tempbackend.codes;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF for REST APIs
                .csrf(csrf -> csrf.disable())

                // Configure CORS to allow frontend communication
                .cors(cors -> {})

                // Define access control for different API endpoints
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/companies/**", "/api/userlevels/**", "/api/companyuser/**", "/api/internal-users/**", "/api/auth/**", "/api/security-officer/**", "/api/attendance/**").permitAll()
                        .requestMatchers("/**").permitAll() // Allows all endpoints for now (Remove in production)
                        .anyRequest().authenticated()
                )

                // Disable default login form and basic authentication
                .formLogin(login -> login.disable())
                .httpBasic(basic -> basic.disable())

                // Allow stateless session management (ideal for JWT authentication)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                );

        return http.build();
    }
}