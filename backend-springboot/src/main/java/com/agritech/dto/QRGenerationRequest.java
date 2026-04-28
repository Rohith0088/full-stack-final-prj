package com.agritech.dto;

public class QRGenerationRequest {
    private String upiId;
    private String name;
    private Double amount;

    public QRGenerationRequest() {
    }

    public QRGenerationRequest(String upiId, String name, Double amount) {
        this.upiId = upiId;
        this.name = name;
        this.amount = amount;
    }

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
