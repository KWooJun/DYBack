package com.dongyoung.mes.production.productionReport.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductionReportReq {
    private Integer id;
    private Integer stockItemId;
    private String workType;
    private String productName;
    private Double width;
    private Double depth;
    private Double height;
    private String lotNumber;
    private String workStartDate;
    private String workEndDate;
    private Double productionAmount;
    private String productionUnit;
    private Double useAmount;
    private String useUnit;
    private String note;
    private String productionStatus;

    private List<Integer> fileIds;
    private List<Integer> keepFileIds;
}
