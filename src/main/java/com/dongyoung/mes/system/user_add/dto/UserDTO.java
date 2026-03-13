package com.dongyoung.mes.system.user_add.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    private Integer id; //사용자 ID

    private Integer departmentId;   //부서 ID

    private Integer groupId;    //그룹 ID

    private Integer positionId; //직책 ID

    private String userName;

    private String email;

    private String socialSecurityNumber;    //주민등록번호

    private String phone;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate hireDate; // 입사일

    private String address;

    private Boolean isUsed;

}
