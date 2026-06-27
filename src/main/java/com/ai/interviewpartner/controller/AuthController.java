package com.ai.interviewpartner.controller;

import com.ai.interviewpartner.dto.AuthResponse;
import com.ai.interviewpartner.dto.LoginRequest;
import com.ai.interviewpartner.dto.SignupRequest;
import com.ai.interviewpartner.dto.UserResponse;
import com.ai.interviewpartner.entity.User;
import com.ai.interviewpartner.service.AuthService;
import com.ai.interviewpartner.web.SessionKeys;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@RequestBody SignupRequest request, HttpServletRequest servletRequest) {
        User user = authService.signup(request);
        createLoginSession(servletRequest, user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(AuthResponse.success("Signup successful", UserResponse.from(user)));
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request, HttpServletRequest servletRequest) {
        User user = authService.login(request);
        createLoginSession(servletRequest, user);
        return AuthResponse.success("Login successful", UserResponse.from(user));
    }

    @PostMapping("/logout")
    public AuthResponse logout(HttpServletRequest servletRequest) {
        HttpSession session = servletRequest.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return AuthResponse.success("Logout successful", null);
    }

    @GetMapping("/me")
    public UserResponse currentUser(HttpSession session) {
        Long userId = (Long) session.getAttribute(SessionKeys.USER_ID);
        return authService.findUserResponseById(userId);
    }

    private void createLoginSession(HttpServletRequest servletRequest, User user) {
        HttpSession existingSession = servletRequest.getSession(false);
        if (existingSession != null) {
            existingSession.invalidate();
        }

        HttpSession session = servletRequest.getSession(true);
        session.setAttribute(SessionKeys.USER_ID, user.getId());
        session.setAttribute(SessionKeys.USER_NAME, user.getName());
    }
}
