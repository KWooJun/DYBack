package com.dongyoung.mes.baseInfo.products.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdProductReq {
    private Integer id;
    private Double width;
    private Double depth;
    private Double height;
    private String productName;
    private String unit;
    private Double weight;
    private String note;
}
