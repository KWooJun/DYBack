package com.dongyoung.mes.baseInfo.products.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SelProductReq {
    private Integer id;
    private String materialsName;
    private String productName;
    private Double width;
    private Double depth;
    private Double height;
    private String unit;
    private Double weight;
    private String categoryName;
    private String createdAt;
    private String note;
}
