package com.rapido.controller;

import com.rapido.dto.LoginRequest;
import com.rapido.dto.RegisterRequest;
import com.rapido.entity.User;
import com.rapido.repository.UserRepository;
import com.rapido.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    // REGISTER API
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody RegisterRequest request) {

        User user = new User();

        user.setUsername(
                request.getUsername()
        );

        user.setPassword(
                request.getPassword()
        );

        user.setRole(
                request.getRole()
        );

        userRepository.save(
                user
        );

        return ResponseEntity.ok(
                "User Registered Successfully"
        );
    }

    // LOGIN API
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        User user =
                userRepository.findByUsername(
                        request.getUsername()
                ).orElse(null);

        // User Not Found
        if (user == null) {

            return ResponseEntity
                    .badRequest()
                    .body("User Not Found");
        }

        // Password Validation
        if (!user.getPassword()
                .equals(request.getPassword())) {

            return ResponseEntity
                    .badRequest()
                    .body("Invalid Password");
        }

        // Generate JWT Token
        String token =
                jwtUtil.generateToken(
                        user.getUsername()
                );

        return ResponseEntity.ok(
                token
        );
    }
}