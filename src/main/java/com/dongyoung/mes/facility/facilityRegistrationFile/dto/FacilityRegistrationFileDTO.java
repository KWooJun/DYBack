package com.dongyoung.mes.facility.facilityRegistrationFile.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacilityRegistrationFileDTO {
    private Integer id;
    private Integer machineId;
    private String fileName;
    private String fileAddress;
    private String fileSize;
    private String createdAt;
}
