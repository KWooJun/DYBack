package com.dongyoung.mes.system.profile;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

public class ProfileDTO {

    @Data
    @Builder
    public static class ModuleRoleDTO {
        private int moduleId;
        private boolean read;
        private boolean create;
        private boolean update;
        private boolean delete;
        private boolean hidden;

    }


    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RequestDTO{

        private String userName;
        private String phone;
        private String address;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ResponseDTO{

        private Integer id;

        private List<ModuleRoleDTO> roles;

        private String businessOfficeName;
        private Integer departmentId;
        private String department;
        private Integer groupId;
        private String group;
        private Integer positionId;
        private String position;

        private String userName;
        private String email;
        private String socialSecurityNumber;
        private String phone;

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        private LocalDate hireDate;

        private String address;
    }
}
