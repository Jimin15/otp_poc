package com.example.otp.controller;

import com.example.otp.service.OtpService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OtpController.class) // Web 계층만 로딩하여 OtpController를 테스트하는 전용 어노테이션
class OtpControllerTest {

    @Autowired
    private MockMvc mockMvc; // 실제 서버를 띄우지 않고 HTTP 요청/응답을 시뮬레이션하는 도구(Mock 객체)

    @MockBean
    private OtpService otpService; // OtpController가 의존하는 서비스 계층을 가짜(Mock) 객체로 대체

    @Test
    void sendOtp_shouldReturnOk() throws Exception {
        // given: 테스트에 사용할 휴대폰 번호 준비
        String phoneNumber = "01012345678";

        // when & then: /api/otp/send 엔드포인트에 POST 요청을 보내고 결과 검증
        mockMvc.perform(post("/api/otp/send")
                        .param("phoneNumber", phoneNumber) // 요청 파라미터(phoneNumber) 전달
                        .contentType(MediaType.APPLICATION_JSON)) // 요청 본문 타입 설정
                .andExpect(status().isOk()) // HTTP 200 OK 기대
                .andExpect(content().string("OTP가 [" + phoneNumber + "]로 발송되었습니다.")); // 응답 본문 검증

        // 컨트롤러가 내부적으로 otpService.generateAndSendOtp(phoneNumber) 호출했는지 확인
        verify(otpService).generateAndSendOtp(phoneNumber);
    }

    @Test
    void verifyOtp_success() throws Exception {
        // given: otpService.verifyOtp()가 true를 반환하도록 설정 (정상 인증 시나리오)
        Mockito.when(otpService.verifyOtp("01012345678", "123456")).thenReturn(true);

        // when & then: /api/otp/verify에 올바른 OTP를 전달했을 때
        mockMvc.perform(post("/api/otp/verify")
                        .param("phoneNumber", "01012345678") // 요청 파라미터(phoneNumber)
                        .param("otp", "123456")) // 요청 파라미터(otp)
                .andExpect(status().isOk()) // HTTP 200 OK 기대
                .andExpect(content().string("OTP 인증 성공")); // 응답 본문 검증
    }

    @Test
    void verifyOtp_fail() throws Exception {
        // given: otpService.verifyOtp()가 false를 반환하도록 설정 (잘못된 OTP 시나리오)
        Mockito.when(otpService.verifyOtp("01012345678", "000000")).thenReturn(false);

        // when & then: /api/otp/verify에 잘못된 OTP를 전달했을 때
        mockMvc.perform(post("/api/otp/verify")
                        .param("phoneNumber", "01012345678") // 요청 파라미터(phoneNumber)
                        .param("otp", "000000")) // 요청 파라미터(otp)
                .andExpect(status().isUnauthorized()) // HTTP 401 Unauthorized 기대
                .andExpect(content().string("OTP 인증 실패")); // 응답 본문 검증
    }
}
