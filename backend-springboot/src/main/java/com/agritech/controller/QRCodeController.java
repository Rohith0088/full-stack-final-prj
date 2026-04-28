package com.agritech.controller;

import com.agritech.dto.QRGenerationRequest;
import com.agritech.service.QRCodeService;
import com.google.zxing.WriterException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class QRCodeController {

    private final QRCodeService qrCodeService;

    public QRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @PostMapping("/generate-qr")
    public ResponseEntity<?> generateQRCode(@RequestBody QRGenerationRequest request) {
        try {
            return ResponseEntity.ok(qrCodeService.generateUPIQRCode(request));
        } catch (WriterException ex) {
            return ResponseEntity.status(500).body(Map.of("error", "QR generation failed"));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(Map.of("error", "QR generation failed: " + ex.getMessage()));
        }
    }
}
