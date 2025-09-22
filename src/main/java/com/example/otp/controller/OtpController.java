package com.example.otp.controller;

import com.example.otp.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController // REST API 컨트롤러임을 선언 (JSON 또는 문자열을 직접 반환)
@RequestMapping("/api/otp") // 이 컨트롤러의 모든 엔드포인트는 /api/otp 하위 URL로 매핑됨
@RequiredArgsConstructor // final 필드인 otpService를 자동 생성자 주입
public class OtpController {

    private final OtpService otpService; // OTP 생성, 전송, 검증 로직을 담당하는 서비스

    /**
     * OTP 발송 API
     * 사용자가 입력한 전화번호로 OTP를 생성하고 SMS를 통해 발송한다.
     *
     * 예시 요청: POST /api/otp/send?phoneNumber=01012345678
     * 응답: "OTP가 [01012345678]로 발송되었습니다."
     */
    @PostMapping("/send")
    public ResponseEntity<String> sendOtp(@RequestParam String phoneNumber) {
        otpService.generateAndSendOtp(phoneNumber); // OTP 생성 및 발송 로직 실행
        return ResponseEntity.ok("OTP가 [" + phoneNumber + "]로 발송되었습니다.");
    }

    /**
     * OTP 검증 API
     * 사용자가 입력한 OTP가 서버에 저장된 OTP와 일치하는지 확인한다.
     *
     * 예시 요청: POST /api/otp/verify?phoneNumber=01012345678&otp=123456
     * 성공 시: HTTP 200 OK + "OTP 인증 성공"
     * 실패 시: HTTP 401 Unauthorized + "OTP 인증 실패"
     */
    @PostMapping("/verify")
    public ResponseEntity<String> verifyOtp(@RequestParam String phoneNumber,
                                            @RequestParam String otp) {
        return otpService.verifyOtp(phoneNumber, otp) // OTP 검증 실행
                ? ResponseEntity.ok("OTP 인증 성공") // 일치하면 성공
                : ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("OTP 인증 실패"); // 불일치하면 실패
    }
}
