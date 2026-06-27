package com.ai.interviewpartner.service;

import com.ai.interviewpartner.dto.LoginRequest;
import com.ai.interviewpartner.dto.SignupRequest;
import com.ai.interviewpartner.dto.UserResponse;
import com.ai.interviewpartner.entity.User;
import com.ai.interviewpartner.exception.InvalidCredentialsException;
import com.ai.interviewpartner.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User signup(SignupRequest request) {
        String name = clean(request.getName());
        String email = clean(request.getEmail()).toLowerCase();
        String password = request.getPassword();

        validateSignup(name, email, password);
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email is already registered.");
        }

        String passwordHash = passwordEncoder.encode(password);
        return userRepository.save(new User(name, email, passwordHash));
    }

    @Transactional(readOnly = true)
    public User login(LoginRequest request) {
        String email = clean(request.getEmail()).toLowerCase();
        String password = request.getPassword();

        if (email.isBlank() || password == null || password.isBlank()) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password."));

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }

        return user;
    }

    @Transactional(readOnly = true)
    public UserResponse findUserResponseById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new InvalidCredentialsException("Session user was not found."));
        return UserResponse.from(user);
    }

    private void validateSignup(String name, String email, String password) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }
        if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("A valid email is required.");
        }
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters.");
        }
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
