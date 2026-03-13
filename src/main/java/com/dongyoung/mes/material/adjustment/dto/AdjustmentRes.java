package com.dongyoung.mes.material.adjustment.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdjustmentRes {
    // 재고 정보
    private Integer stockItemId;
    private String stockCategory;
    private String itemName;
    private Double width;
    private Double depth;
    private Double height;
    private String spec;
    private String unit;
    private Double stockAmount;
    private String stockUnit;
    private Integer unitAmount;
}
