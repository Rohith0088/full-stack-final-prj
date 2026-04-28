package com.agritech.dto;

public class QRGenerationResponse {
    private String qrImage;
    private String upiString;

    public QRGenerationResponse() {
    }

    public QRGenerationResponse(String qrImage, String upiString) {
        this.qrImage = qrImage;
        this.upiString = upiString;
    }

    public String getQrImage() {
        return qrImage;
    }

    public void setQrImage(String qrImage) {
        this.qrImage = qrImage;
    }

    public String getUpiString() {
        return upiString;
    }

    public void setUpiString(String upiString) {
        this.upiString = upiString;
    }
}
