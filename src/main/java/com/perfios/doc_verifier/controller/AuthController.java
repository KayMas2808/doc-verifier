package com.perfios.doc_verifier.controller;

import com.perfios.doc_verifier.dto.AuthRequest;
import com.perfios.doc_verifier.dto.AuthResponse;
import com.perfios.doc_verifier.entity.User;
import com.perfios.doc_verifier.model.Role;
import com.perfios.doc_verifier.repository.UserRepository;
import com.perfios.doc_verifier.security.JwtUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    // A method to create dummy users on startup for testing
    @PostConstruct
    public void createDummyUsers() {
        if (userRepository.count() == 0) {
            User analyst = new User();
            analyst.setUsername("analyst");
            analyst.setPassword(passwordEncoder.encode("password"));
            analyst.setRole(Role.ANALYST);

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("password"));
            admin.setRole(Role.ADMIN);

            userRepository.saveAll(List.of(analyst, admin));
            System.out.println("Created dummy users: analyst/password and admin/password");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthRequest authRequest) throws Exception {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));

        final UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUsername());
        final String jwt = jwtUtil.generateToken(userDetails);

        return ResponseEntity.ok(new AuthResponse(jwt));
    }
}