package com.dongyoung.mes.system.user_add.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
public class UserInfoDTO {
    private Integer id;
    private Integer departmentId;
    private Integer groupId;
    private Integer positionId;

    private String userName;
    private String email;
    private String socialSecurityNumber;
    private String phone;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate hireDate;
    private String address;
    private Boolean isUsed;

    public UserInfoDTO(Integer id, Integer departmentId, Integer groupId, Integer positionId,
                       String userName, String email, String socialSecurityNumber, String phone,
                       LocalDate hireDate, String address, Boolean isUsed) {
        this.id = id;
        this.departmentId = departmentId;
        this.groupId = groupId;
        this.positionId = positionId;
        this.userName = userName;
        this.email = email;
        this.socialSecurityNumber = socialSecurityNumber;
        this.phone = phone;
        this.hireDate = hireDate;
        this.address = address;
        this.isUsed = isUsed;
    }
}

