package com.dongyoung.mes.system.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


public class SecurityDTO {

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RequestDTO{
        private Integer failPossibleCycle;
        private Integer pwChangeCycle;
        private Boolean isUsed;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ResponseDTO{

        private Integer id;

        private String userEmail;
        private String userName;
        private Integer failPossibleCycle;
        private Integer pwChangeCycle;
        private Boolean isUsed;
    }

}
