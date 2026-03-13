package com.dongyoung.mes.production.productionPlanDetailFile.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductionPlanDetailFileDTO {
    private Integer id;
    private Integer productionPlanDetailId;
    private String fileName;
    private String fileAddress;
    private String fileSize;
    private String createdAt;
}
