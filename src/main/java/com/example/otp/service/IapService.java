package com.example.otp.service;

import com.example.otp.dto.VerifyRequest;
import org.springframework.stereotype.Service;

@Service
public class IapService {
    public boolean verifyPurchase(VerifyRequest request) {
        return "google".equalsIgnoreCase(request.getPlatform())
                && request.getToken() != null && !request.getToken().isBlank();
    }
}

