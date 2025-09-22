package com.example.otp.controller;

import com.example.otp.dto.VerifyRequest;
import com.example.otp.dto.VerifyResponse;
import com.example.otp.service.IapService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// 인앱결제 검증 API 컨트롤러
@RestController
@RequestMapping("/iap")
public class IapController {

    private final IapService iapService;

    public IapController(IapService iapService) {
        this.iapService = iapService;
    }

    // POST /iap/verify : 결제 토큰 검증
    @PostMapping("/verify")
    public ResponseEntity<VerifyResponse> verify(@RequestBody VerifyRequest request) {
        boolean valid = iapService.verifyPurchase(request);

        if (valid) {
            return ResponseEntity.ok(VerifyResponse.of(true, "android.test.purchased"));
        } else {
            return ResponseEntity.badRequest().body(VerifyResponse.of(false, null));
        }
    }
}
