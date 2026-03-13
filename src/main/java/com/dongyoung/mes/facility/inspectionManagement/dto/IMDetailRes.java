package com.dongyoung.mes.facility.inspectionManagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IMDetailRes {
    private Integer id;
    private Integer machineId;
    private String inspectionAt;
    private String inspectionCategory;
    private String inspectionDetail;
    private String inspectionResult;
    private String specialNote;
    private String userName;
}
