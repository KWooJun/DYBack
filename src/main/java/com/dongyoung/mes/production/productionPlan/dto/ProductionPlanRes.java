package com.dongyoung.mes.production.productionPlan.dto;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductionPlanRes {
    private Integer id;
    private String planTitle;
    private int defYear;
    private int defMonth;
    private String createUserName;
    private String createdAt;

    private String fileIds;
    private String fileNames;
    private List<Integer> fileId;
    private List<String> fileName;
}
