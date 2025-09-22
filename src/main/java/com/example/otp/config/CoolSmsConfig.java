package com.example.otp.config;

import lombok.Getter;
import lombok.Setter;
import net.nurigo.sdk.NurigoApp;
import net.nurigo.sdk.message.service.DefaultMessageService;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "coolsms")
@Getter @Setter
public class CoolSmsConfig {
    private String apiKey;
    private String apiSecret;
    private String senderPhone;

    // CoolSMS SDK에서 제공하는 메시지 서비스 객체를 Bean으로 등록
    @Bean
    public DefaultMessageService messageService() {
        // NurigoApp.INSTANCE.initialize(...) 메서드로
        // API 키, 시크릿, 기본 URL을 지정해서 messageService 생성
        return NurigoApp.INSTANCE.initialize(apiKey, apiSecret, "https://api.coolsms.co.kr");
    }
}

