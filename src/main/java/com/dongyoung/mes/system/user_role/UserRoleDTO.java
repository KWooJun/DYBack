package com.dongyoung.mes.system.user_role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


public class UserRoleDTO {

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RequestDTO{

        private Integer userId;
        private Integer moduleId;

        private Boolean isHidden;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ResponseDTO{

        private Integer id;
        private Integer userId;

        private Integer moduleId;
        private String moduleName;

        private Boolean isHidden;

    }

}
