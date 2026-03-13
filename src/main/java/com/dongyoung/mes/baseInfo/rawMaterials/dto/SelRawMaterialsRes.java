package com.dongyoung.mes.baseInfo.rawMaterials.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SelRawMaterialsRes {
    private Integer id;
    private String category;
    private String materialsName;
    private Double width;
    private Double depth;
    private Double height;
    private String unit;
    private String createdAt;
    private String note;
}
