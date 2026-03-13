package com.dongyoung.mes.system.login;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class LoginDTO {

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RequestDTO {
        private String email;
        private String password;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ResponseDTO {
        private String refreshToken;
        private String accessToken;
        private String loginStatus;
        private String pwChange;


    }


}
