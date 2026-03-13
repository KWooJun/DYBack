package com.dongyoung.mes.production.productionPlanDetail.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductionPlanDetailReq {
    private Integer id;
    private Integer productionPlanId;
    private Integer contractorId;
    private Integer productsId;
    @JsonIgnore
    private Integer userId;
    private Double planAmount;
    private Double width;
    private Double depth;
    private Double height;
    private String note;
}
