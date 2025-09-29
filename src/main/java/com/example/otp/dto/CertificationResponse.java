package com.example.otp.dto;

import lombok.Data;

@Data
public class CertificationResponse {
    private int code;
    private String message;
    private CertificationData response;

    @Data
    public static class CertificationData {
        private String imp_uid;
        private String merchant_uid;
        private String name;
        private String gender;
        private String birth;
        private String phone;
        private String carrier;
        private boolean certified;
    }
}