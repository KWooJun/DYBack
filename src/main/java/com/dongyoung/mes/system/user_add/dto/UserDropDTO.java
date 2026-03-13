package com.dongyoung.mes.system.user_add.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDropDTO {

    private Integer id;
    private String userName;
    private String position;

}
