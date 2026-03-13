package com.dongyoung.mes.production.productionPlanDetail.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SelProducts {
    private Integer productsId;
    private String productName;
    private Double width;
    private Double depth;
    private Double height;
    private Integer contractorId;
    private String unit;
}
