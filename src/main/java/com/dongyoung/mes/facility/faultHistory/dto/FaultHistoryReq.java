package com.dongyoung.mes.facility.faultHistory.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FaultHistoryReq {
    private Integer id;
    private Integer machineId;
    private String failureCategory;
    private String failureDetail;
    private String failureStart;
    private String failureEnd;
    private String failureSolution;
    private String note;
    private String userName;
}
