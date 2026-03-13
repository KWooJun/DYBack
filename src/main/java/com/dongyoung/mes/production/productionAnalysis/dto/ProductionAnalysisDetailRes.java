package com.dongyoung.mes.production.productionAnalysis.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductionAnalysisDetailRes {
    private Integer id;
    private String productionDate;
    private String productName;
    private Double productionAmount;
    private String productionUnit;
    private Double achievementRate;
    private Double cumulativeProduction;
    private Double cumulativeAchievementRate;
    private String note;
    private Integer noteId;
}
