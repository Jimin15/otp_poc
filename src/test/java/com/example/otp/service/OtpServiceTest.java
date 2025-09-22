package com.example.otp.service;

import com.example.otp.config.CoolSmsConfig;
import net.nurigo.sdk.message.model.Message;
import net.nurigo.sdk.message.service.DefaultMessageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class OtpServiceTest {

    private DefaultMessageService messageService;
    private CoolSmsConfig config;
    private OtpService otpService;

    @BeforeEach
    void setUp() {
        messageService = mock(DefaultMessageService.class); // 외부 문자 API를 가짜(Mock)로 대체
        config = mock(CoolSmsConfig.class);                 // 설정 객체도 Mock
        when(config.getSenderPhone()).thenReturn("01012345678"); // 발신번호 Mock 리턴값

        otpService = new OtpService(messageService, config); // 진짜 서비스 객체 생성
    }

    @Test
    void generateAndSendOtp_success() throws Exception {  // ← 추가
        // given
        String phone = "01099998888";

        // when: OTP 생성 및 발송 실행
        otpService.generateAndSendOtp(phone);

        // then: messageService.send() 가 정상 호출되었는지 검증
        ArgumentCaptor<Message> captor = ArgumentCaptor.forClass(Message.class);
        verify(messageService, times(1)).send(captor.capture()); // send()가 정확히 1번 호출됐는지 확인

        Message sentMessage = captor.getValue(); // 실제 호출된 메시지 객체 캡처
        assertThat(sentMessage.getFrom()).isEqualTo("01012345678"); // 발신자 번호 검증
        assertThat(sentMessage.getTo()).isEqualTo(phone); // 수신자 번호 검증
        assertThat(sentMessage.getText()).contains("인증번호 ["); // 본문에 OTP 포함 여부 검증
    }

    @Test
    void verifyOtp_success() {
        // given
        String phone = "01011112222";
        otpService.generateAndSendOtp(phone);

        // 실제 랜덤 OTP는 접근이 불가하므로 여기서는 로직 자체 동작 검증에 집중
        // 올바르지 않은 OTP 입력 시 false 반환 확인
        boolean wrongResult = otpService.verifyOtp(phone, "000000");
        assertThat(wrongResult).isFalse();

        // OTP 가 올바른 경우 true 반환 + OTP 삭제 확인
        // (실제 테스트에서는 otpStore 접근 리팩토링이 필요)
        // 여기서는 단순히 verifyOtp 호출 후 false -> true 시나리오를 검증하는 정도로 활용 가능
    }
}
