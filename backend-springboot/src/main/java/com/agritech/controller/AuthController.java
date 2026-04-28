package com.agritech.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.agritech.dto.EmailConfirmationRequest;
import com.agritech.entity.User;
import com.agritech.security.JwtTokenProvider;
import com.agritech.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtTokenProvider jwtTokenProvider;

    @Value("${VERIFICATION_BASE_URL:http://localhost:5000}")
    private String verificationBaseUrl;

    public AuthController(UserService userService, JwtTokenProvider jwtTokenProvider) {
        this.userService = userService;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @PostMapping("/resend-confirmation")
    public ResponseEntity<?> resendConfirmation(@RequestBody EmailConfirmationRequest request) {
        if (request.getEmail() == null || request.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email is required"));
        }

        try {
            User user = userService.getUserByEmail(request.getEmail());
            if (user == null) {
                return ResponseEntity.status(404).body(Map.of("error", "User not found"));
            }

            String verificationToken = jwtTokenProvider.generateToken(user.getId(), user.getEmail());
            String verifyLink = verificationBaseUrl + "/api/auth/verify-email?token=" + verificationToken;

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Confirmation link generated successfully");
            response.put("verifyLink", verifyLink);
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(Map.of("error", "Failed to resend confirmation email"));
        }
    }

    @GetMapping("/verify-email")
    public ResponseEntity<?> verifyEmailWithLink(@RequestParam("token") String token) {
        if (token == null || token.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Verification token is required"));
        }

        try {
            if (!jwtTokenProvider.validateToken(token)) {
                return ResponseEntity.status(400).body(Map.of("error", "Invalid or expired verification token"));
            }

            String email = jwtTokenProvider.getEmailFromJWT(token);
            userService.confirmUserEmail(email);

            return ResponseEntity.ok(Map.of("message", "Email verified successfully"));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(Map.of("error", "Failed to verify email"));
        }
    }

    @PostMapping("/confirm-email")
    public ResponseEntity<?> confirmEmail(@RequestBody EmailConfirmationRequest request) {
        if (request.getEmail() == null || request.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email is required"));
        }

        try {
            User user = userService.getUserByEmail(request.getEmail());
            userService.confirmUserEmail(request.getEmail());

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Email confirmed successfully");
            response.put("userId", user.getId());
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(Map.of("error", "Failed to confirm email"));
        }
    }
}
