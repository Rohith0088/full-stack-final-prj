package com.agritech.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.stereotype.Service;

import com.agritech.dto.QRGenerationRequest;
import com.agritech.dto.QRGenerationResponse;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

@Service
public class QRCodeService {

    private static final String DEFAULT_MERCHANT_UPI = "yadarohit1235@okicici";

    public QRGenerationResponse generateUPIQRCode(QRGenerationRequest request) throws WriterException, IOException {
        String upiId = hasText(request.getUpiId()) ? request.getUpiId() : DEFAULT_MERCHANT_UPI;
        String merchantName = hasText(request.getName()) ? request.getName() : "AgriTech Marketplace";
        Double requestedAmount = request.getAmount();
        String amount = requestedAmount == null ? "0.0" : requestedAmount.toString();

        String upiString = String.format(
                "upi://pay?pa=%s&pn=%s&am=%s&cu=INR",
                URLEncoder.encode(upiId, StandardCharsets.UTF_8),
                URLEncoder.encode(merchantName, StandardCharsets.UTF_8),
                amount
        );

        BitMatrix bitMatrix = new MultiFormatWriter().encode(
                upiString,
                BarcodeFormat.QR_CODE,
                300,
                300
        );

        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
            String qrImage = "data:image/png;base64," + Base64.getEncoder().encodeToString(outputStream.toByteArray());
            return new QRGenerationResponse(qrImage, upiString);
        }
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
