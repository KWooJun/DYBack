package com.dongyoung.mes.production.productionPerformance.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductionPerformanceRes {
    private String workEndDate;
    private String workSerialNumber;
    private String productName;
    private Double width;
    private Double depth;
    private Double height;
    private String spec;
    private String contractorName;
    private String lotNumber;
    private Double useAmount;
    private String useUnit;
    private Double productionAmount;
    private String productionUnit;
    private Double unitAmount;
}
