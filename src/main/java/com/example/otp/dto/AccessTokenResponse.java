package com.example.otp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccessTokenResponse {
    private int code;
    private String message;
    private Response response;

    @Getter @Setter
    public static class Response {
        private String access_token;
        private long now;
        private long expired_at;
    }
}
