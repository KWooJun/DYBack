package com.dongyoung.mes.material.paymentManagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PMRes {
    private Integer id;
    private String stockCategory;
    private String itemName;
    private Double width;
    private Double depth;
    private Double height;
    private String spec;
    private String unit;
    private Integer unitAmount;
    private Double stockAmount;
    private String stockUnit;
    private Double minimumAmount;
    private String note;
}
