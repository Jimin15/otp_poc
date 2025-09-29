package com.example.otp.dto;

import lombok.Data;

@Data
public class TokenResponse {
    private int code;
    private String message;
    private TokenData response;

    @Data
    public static class TokenData {
        private String access_token;
        private long now;
        private long expired_at;
    }
}