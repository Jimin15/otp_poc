package com.example.otp.dto;

import lombok.Data;

@Data
public class CertificationRequest {
    private String merchant_uid;
    private String carrier;
    private String name;
    private String phone;
    private String birth;
    private String gender;
}