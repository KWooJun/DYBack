package com.dongyoung.mes.production.productionReport.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SelProductionPlanRes {
    private Integer id;
    private String planSerialNumber;
    private Double width;
    private Double depth;
    private Double height;
}
