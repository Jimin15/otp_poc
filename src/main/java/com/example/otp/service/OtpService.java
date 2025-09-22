package com.example.otp.service;

import com.example.otp.config.CoolSmsConfig;
import net.nurigo.sdk.message.model.Message;
import net.nurigo.sdk.message.service.DefaultMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final DefaultMessageService messageService; // CoolSMS SDK
    private final CoolSmsConfig config;                 // 설정 주입

    // OTP 저장소 (Redis 대신 사용)
    // key: phoneNumber, value: otp
    private final Map<String, String> otpStore = new ConcurrentHashMap<>();

    // OTP 생성 + SMS 발송
    public void generateAndSendOtp(String phoneNumber) {
        // 6자리 랜덤 OTP 생성
        String otp = String.valueOf((int)(Math.random() * 900000) + 100000);

        // 메모리에 저장 (실서비스라면 Redis/DB 권장)
        otpStore.put(phoneNumber, otp);

        // SMS 발송
        sendSms(phoneNumber, "인증번호 [" + otp + "] 를 입력해주세요. (테스트용)");
    }

    // 실제 SMS 발송 메서드
    private void sendSms(String phoneNumber, String content) {
        Message message = new Message();
        message.setFrom(config.getSenderPhone()); // 발신자 번호 (등록된 번호만 가능)
        message.setTo(phoneNumber);               // 수신자 번호 (사용자가 입력한 번호)
        message.setText(content);                 // 메시지 내용

        try {
            messageService.send(message);         // CoolSMS API 호출
        } catch (Exception e) {
            throw new RuntimeException("SMS 발송 실패", e);
        }
    }

    // OTP 검증
    public boolean verifyOtp(String phoneNumber, String otp) {
        String savedOtp = otpStore.get(phoneNumber);

        // 저장된 OTP와 비교
        if (savedOtp != null && savedOtp.equals(otp)) {
            otpStore.remove(phoneNumber); // 성공 시 삭제 (재사용 방지)
            return true;
        }
        return false;
    }
}
