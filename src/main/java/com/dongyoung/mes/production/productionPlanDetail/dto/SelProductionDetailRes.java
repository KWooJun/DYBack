package com.dongyoung.mes.production.productionPlanDetail.dto;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SelProductionDetailRes {
    private Integer id;
    private String createdAt;
    private Integer productionPlanId;
    private String productName;
    private String materialsName;
    private Double width;
    private Double depth;
    private Double height;
    private Double planAmount;
    private String productionUnit;
    private String note;
}
