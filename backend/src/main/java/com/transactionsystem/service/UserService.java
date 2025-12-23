package com.transactionsystem.service;

import com.transactionsystem.dto.*;
import com.transactionsystem.exception.DuplicateUserException;
import com.transactionsystem.exception.UserNotFoundException;
import com.transactionsystem.model.User;
import com.transactionsystem.repository.UserRepository;
import java.math.BigDecimal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
        UserRepository userRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User registerUser(RegisterRequest request) {
        // Check for duplicate username
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateUserException(
                "Username already exists: " + request.getUsername()
            );
        }

        // Check for duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateUserException(
                "Email already exists: " + request.getEmail()
            );
        }

        // Create new user with default balance
        User user = User.builder()
            .username(request.getUsername())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .balance(new BigDecimal("1000.00")) // Initial balance for demo
            .build();

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User getUserByUsername(String username) {
        return userRepository
            .findByUsername(username)
            .orElseThrow(() ->
                new UserNotFoundException("User not found: " + username)
            );
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository
            .findById(id)
            .orElseThrow(() ->
                new UserNotFoundException("User not found with ID: " + id)
            );
    }

    @Transactional(readOnly = true)
    public UserBalanceResponse getUserBalance(Long userId) {
        User user = getUserById(userId);
        return UserBalanceResponse.builder()
            .userId(user.getId())
            .username(user.getUsername())
            .balance(user.getBalance())
            .build();
    }
}
