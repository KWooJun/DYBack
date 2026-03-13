package com.dongyoung.mes.production.productionPlanFile.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductionPlanFileDTO {
    private Integer id;
    private Integer productionPlanId;
    private String fileName;
    private String fileAddress;
    private String fileSize;
    private String createdAt;
}
