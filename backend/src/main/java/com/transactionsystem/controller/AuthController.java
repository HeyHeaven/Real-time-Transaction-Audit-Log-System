package com.transactionsystem.controller;

import com.transactionsystem.dto.LoginRequest;
import com.transactionsystem.dto.LoginResponse;
import com.transactionsystem.dto.RegisterRequest;
import com.transactionsystem.model.User;
import com.transactionsystem.security.JwtTokenProvider;
import com.transactionsystem.service.UserService;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    public AuthController(
        UserService userService,
        PasswordEncoder passwordEncoder,
        JwtTokenProvider tokenProvider
    ) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
        @Valid @RequestBody RegisterRequest request
    ) {
        userService.registerUser(request);
        return ResponseEntity.ok(
            Map.of("message", "User registered successfully")
        );
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
        @Valid @RequestBody LoginRequest request
    ) {
        User user = userService.getUserByUsername(request.getUsername());

        // Verify password
        if (
            !passwordEncoder.matches(request.getPassword(), user.getPassword())
        ) {
            return ResponseEntity.status(401).build();
        }

        // Generate JWT token
        String token = tokenProvider.generateToken(
            user.getId(),
            user.getUsername()
        );

        LoginResponse response = LoginResponse.builder()
            .token(token)
            .userId(user.getId())
            .username(user.getUsername())
            .balance(user.getBalance())
            .build();

        return ResponseEntity.ok(response);
    }
}
