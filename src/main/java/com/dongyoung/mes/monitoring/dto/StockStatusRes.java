package com.dongyoung.mes.monitoring.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockStatusRes {
    private String stockCategory;
    private String itemName;
    private Double width;
    private Double depth;
    private Double height;
    private String unit;
    private Integer stockAmount;
    private String stockUnit;
    private String userName;
    private String note;
    private String spec;
}
