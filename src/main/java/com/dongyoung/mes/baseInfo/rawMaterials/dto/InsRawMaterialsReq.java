package com.dongyoung.mes.baseInfo.rawMaterials.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InsRawMaterialsReq {
    private Integer contractorId;
    private String category;
    private String materialsName;
    private Double width;
    private Double depth;
    private Double height;
    private String unit;
    private String note;
    private String createdAt;
}
