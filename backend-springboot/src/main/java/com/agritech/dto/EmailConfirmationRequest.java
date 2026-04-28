package com.agritech.dto;

public class EmailConfirmationRequest {
    private String email;

    public EmailConfirmationRequest() {
    }

    public EmailConfirmationRequest(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
