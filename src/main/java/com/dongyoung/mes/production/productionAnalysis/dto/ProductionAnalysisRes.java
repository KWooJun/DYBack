package com.dongyoung.mes.production.productionAnalysis.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductionAnalysisRes {
    private Integer id;
    private String defYearMonth;
    private String defYear;
    private String defMonth;
    private String productName;
    private String planAmount;
}
