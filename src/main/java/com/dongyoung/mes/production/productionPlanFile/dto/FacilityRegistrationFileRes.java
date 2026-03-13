package com.dongyoung.mes.production.productionPlanFile.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacilityRegistrationFileRes {
    private Integer id;
    private Integer machineId;
    private String fileName;
    private String fileAddress;
    private String fileSize;
    private String createdAt;
}
