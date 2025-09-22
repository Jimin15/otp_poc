package com.example.otp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(staticName = "of")
public class VerifyResponse {
    private final boolean success;
    private final String productId;
}

