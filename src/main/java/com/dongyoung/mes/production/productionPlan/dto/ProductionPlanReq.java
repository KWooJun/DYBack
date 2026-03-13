package com.dongyoung.mes.production.productionPlan.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductionPlanReq {
    private Integer id;
    private Integer userId;
    private String createUserName;
    private Integer defYear;
    private Integer defMonth;
    private String planTitle;

    private List<Integer> fileIds;
    private List<Integer> keepFileIds;
}
