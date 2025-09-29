package com.example.otp.controller;

import com.example.otp.dto.CertificationResponse;
import com.example.otp.service.CertificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/certification")
@RequiredArgsConstructor
public class CertificationController {

    private final CertificationService certificationService;

    @GetMapping("/{imp_uid}")
    public ResponseEntity<CertificationResponse> getCertificationInfo(@PathVariable("imp_uid") String impUid) {
        try {
            CertificationResponse certification = certificationService.getCertification(impUid);
            // 💡 여기서 응답받은 사용자 정보(이름, 휴대폰번호, 생년월일 등)를
            // DB와 대조하거나 신규 저장하는 등의 실제 비즈니스 로직을 구현합니다.
            return ResponseEntity.ok(certification);
        } catch (Exception e) {
            // 서버 에러 처리
            return ResponseEntity.internalServerError().build();
        }
    }
}