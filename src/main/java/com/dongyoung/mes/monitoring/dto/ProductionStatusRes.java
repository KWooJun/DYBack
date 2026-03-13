package com.dongyoung.mes.monitoring.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductionStatusRes {
    private String year;
    private String month;
    private Integer totalPlanAmount;
    private Integer totalProductionAmount;
    private Double achievementRate;
}
