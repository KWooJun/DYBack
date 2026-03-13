package com.dongyoung.mes.material.paymentManagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PMReq {
    private Integer id;
    private String stockUnit;
    private Double minimumAmount;
    private String note;
}
