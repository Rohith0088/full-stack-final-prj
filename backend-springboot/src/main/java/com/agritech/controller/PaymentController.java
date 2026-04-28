package com.agritech.controller;

import com.agritech.dto.PaymentIntentRequest;
import com.agritech.service.StripeService;
import com.stripe.exception.StripeException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PaymentController {

    private final StripeService stripeService;

    public PaymentController(StripeService stripeService) {
        this.stripeService = stripeService;
    }

    @PostMapping("/create-payment-intent")
    public ResponseEntity<?> createPaymentIntent(@RequestBody PaymentIntentRequest request) {
        try {
            return ResponseEntity.ok(stripeService.createPaymentIntent(request));
        } catch (StripeException ex) {
            return ResponseEntity.status(500).body(Map.of("error", ex.getMessage()));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(Map.of("error", "Payment creation failed"));
        }
    }

    @GetMapping("/payment-status/{paymentIntentId}")
    public ResponseEntity<?> getPaymentStatus(@PathVariable String paymentIntentId) {
        try {
            return ResponseEntity.ok(stripeService.getPaymentStatus(paymentIntentId));
        } catch (StripeException ex) {
            return ResponseEntity.status(500).body(Map.of("error", "Could not retrieve payment status"));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(Map.of("error", "Could not retrieve payment status"));
        }
    }

    @PostMapping("/webhook")
    public ResponseEntity<?> handleWebhook(@RequestBody String payload,
                                           @RequestHeader(value = "stripe-signature", required = false) String signature) {
        return ResponseEntity.ok(Map.of("received", true));
    }
}
