package com.agritech.service;

import com.agritech.dto.PaymentIntentRequest;
import com.agritech.dto.PaymentIntentResponse;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StripeService {

    @Value("${stripe.secret-key}")
    private String stripeSecretKey;

    @PostConstruct
    void init() {
        Stripe.apiKey = stripeSecretKey;
    }

    public PaymentIntentResponse createPaymentIntent(PaymentIntentRequest request) throws StripeException {
        if (request.getAmount() == null || request.getAmount() < 1) {
            throw new IllegalArgumentException("Valid amount is required (minimum ₹1)");
        }

        long amountInPaise = Math.round(request.getAmount() * 100);

        Map<String, Object> params = new HashMap<>();
        params.put("amount", amountInPaise);
        params.put("currency", request.getCurrency() == null ? "inr" : request.getCurrency().toLowerCase());
        params.put("description", "AgriTech Marketplace Order - " +
                (request.getCustomerName() == null || request.getCustomerName().isBlank()
                        ? "Customer"
                        : request.getCustomerName()));

        Map<String, Object> metadata = new HashMap<>();
        metadata.put("customerName", request.getCustomerName() == null ? "AgriTech Customer" : request.getCustomerName());
        metadata.put("platform", "AgriTech Marketplace");
        params.put("metadata", metadata);

        Map<String, Object> automaticPaymentMethods = new HashMap<>();
        automaticPaymentMethods.put("enabled", Boolean.TRUE);
        params.put("automatic_payment_methods", automaticPaymentMethods);

        PaymentIntent paymentIntent = PaymentIntent.create(params);

        return new PaymentIntentResponse(
            paymentIntent.getClientSecret(),
            paymentIntent.getId(),
            request.getAmount()
        );
    }

    public Map<String, Object> getPaymentStatus(String paymentIntentId) throws StripeException {
        PaymentIntent paymentIntent = PaymentIntent.retrieve(paymentIntentId);

        Map<String, Object> response = new HashMap<>();
        response.put("status", paymentIntent.getStatus());
        response.put("amount", paymentIntent.getAmount() == null ? null : paymentIntent.getAmount() / 100.0);
        response.put("currency", paymentIntent.getCurrency());
        return response;
    }
}
