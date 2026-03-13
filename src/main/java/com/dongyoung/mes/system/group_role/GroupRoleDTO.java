package com.dongyoung.mes.system.group;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


public class GroupRoleDTO {

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RequestDTO{

        private Integer groupId;
        private Integer moduleId;

        private Boolean masterMode;
        private Boolean readRole;
        private Boolean createRole;
        private Boolean updateRole;
        private Boolean deleteRole;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ResponseDTO{

        private Integer id;
        private Integer groupId;
        private String groupName;

        private Integer moduleId;
        private String moduleName;

        private Boolean masterMode;
        private Boolean readRole;
        private Boolean createRole;
        private Boolean updateRole;
        private Boolean deleteRole;

    }

}
