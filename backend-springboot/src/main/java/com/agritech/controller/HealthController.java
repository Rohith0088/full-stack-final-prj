package com.agritech.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    @Value("${stripe.secret-key:not_configured}")
    private String stripeSecretKey;

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "AgriTech Server running");
        response.put("database", "Supabase PostgreSQL / H2 / MySQL (via Spring profiles)");
        response.put("email", "Spring Mail configured");
        response.put("upiQR", "active");
        response.put("jwt", "enabled");
        response.put("stripe", "not_configured".equals(stripeSecretKey) ? "missing STRIPE_SECRET_KEY in .env" : "configured");
        response.put("services", "available");
        return ResponseEntity.ok(response);
    }
}
