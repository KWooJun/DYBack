package com.dongyoung.mes.material.stockManagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SMRes {
    private Integer id;
    private Integer stockItemId;
    private String stockInOut;
    private String inoutDate;
    private String stockCategory;
    private String itemName;
    private String spec;
    private String unit;
    private Double quantity;
    private String stockUnit;
    private Integer unitAmount;
    private String userName;
    private String note;
}
