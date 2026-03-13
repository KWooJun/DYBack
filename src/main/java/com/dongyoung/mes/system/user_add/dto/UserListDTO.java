package com.dongyoung.mes.system.user_add.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
//@AllArgsConstructor
@NoArgsConstructor
public class UserListDTO {

    private Integer id;

    private String email;
    private String userName;
    private String socialSecurityNumber;    // 주민등록번호
    private String phone;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate hireDate;

    private String department;  // 부서
    private String position;        // 직책
    private String group;   // 그룹

    private Boolean isUsed;


    public UserListDTO(Integer id, String email, String userName, String socialSecurityNumber,
                       String phone, LocalDate hireDate,
                       String department, String position, String group, Boolean isUsed) {
        this.id = id;
        this.email = email;
        this.userName = userName;
        this.socialSecurityNumber = socialSecurityNumber;
        this.phone = phone;
        this.hireDate = hireDate;
        this.department = department;
        this.position = position;
        this.group = group;
        this.isUsed = isUsed;
    }


}
