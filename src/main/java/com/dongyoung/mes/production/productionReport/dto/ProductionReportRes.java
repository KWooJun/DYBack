package com.dongyoung.mes.production.productionReport.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductionReportRes {
    private Integer id;
    private String createdAt;
    private String workSerialNumber;
    private String workType;
    private String productName;
    private Double width;
    private Double depth;
    private Double height;
    private String contractorName;
    private String lotNumber;
    private Double productionAmount;
    private String productionUnit;
    private Double planAmount;
    private Double useAmount;
    private String useUnit;
    private Integer unitAmount;
    private String workStartDate;
    private String workEndDate;
    private String userName;
    private String note;
    private String productionStatus;

    private String fileIds;
    private String fileNames;
    private List<Integer> fileId;
    private List<String> fileName;
}
