package com.dongyoung.mes.facility.faultHistory.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FaultHistoryRes {
    private Integer id;
    private Integer machineId;
    private String machineName;
    private String failureCategory;
    private String failureDetail;
    private String failureStart;
    private String failureEnd;
    private String inactivityTime;
    private String userName;
    private String failureSolution;
    private String note;
}
