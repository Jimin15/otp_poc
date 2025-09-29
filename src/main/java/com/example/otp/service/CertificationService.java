package com.example.otp.service;

import com.example.otp.dto.CertificationResponse;
import com.example.otp.dto.TokenRequest;
import com.example.otp.dto.TokenResponse;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class CertificationService {

    @Value("${iamport.api.key}")
    private String apiKey;

    @Value("${iamport.api.secret}")
    private String apiSecret;

    private final RestTemplate restTemplate = new RestTemplate();

    @PostConstruct
    public void init() {
        System.out.println(">>> IAMPORT API KEY = " + apiKey);
        System.out.println(">>> IAMPORT API SECRET = " + apiSecret);
    }

    // 1. 아임포트 액세스 토큰 발급
    private String getAccessToken() {
        String url = "https://api.iamport.kr/users/getToken";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        TokenRequest tokenRequest = new TokenRequest(apiKey, apiSecret);
        HttpEntity<TokenRequest> entity = new HttpEntity<>(tokenRequest, headers);

        ResponseEntity<TokenResponse> response =
                restTemplate.exchange(url, HttpMethod.POST, entity, TokenResponse.class);

        if (response.getBody() != null && response.getBody().getResponse() != null) {
            return response.getBody().getResponse().getAccess_token();
        } else {
            throw new RuntimeException("아임포트 토큰 발급에 실패했습니다.");
        }
    }

    // 2. imp_uid로 본인인증 결과 조회
    public CertificationResponse getCertification(String impUid) {
        String accessToken = getAccessToken();
        String url = "https://api.iamport.kr/certifications/" + impUid;

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", accessToken);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<CertificationResponse> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, CertificationResponse.class);

        return response.getBody();
    }
}