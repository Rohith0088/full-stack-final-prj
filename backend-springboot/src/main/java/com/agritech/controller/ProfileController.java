package com.agritech.controller;

import com.agritech.dto.UpdateProfileRequest;
import com.agritech.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<?> getProfile() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            Object principal = authentication == null ? null : authentication.getPrincipal();
            if (principal == null || principal.toString().isBlank()) {
                return ResponseEntity.status(401).body(Map.of("error", "User not authenticated"));
            }

            return ResponseEntity.ok(userService.getUserProfile(principal.toString()));
        } catch (Exception ex) {
            return ResponseEntity.status(404).body(Map.of("error", "Profile not found"));
        }
    }

    @PutMapping
    public ResponseEntity<?> updateProfile(@RequestBody UpdateProfileRequest request) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            Object principal = authentication == null ? null : authentication.getPrincipal();
            if (principal == null || principal.toString().isBlank()) {
                return ResponseEntity.status(401).body(Map.of("error", "User not authenticated"));
            }

            return ResponseEntity.ok(userService.updateUserProfile(principal.toString(), request));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(Map.of("error", "Profile not found"));
        }
    }
}
