package com.dongyoung.mes.pop.failure.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FailureRes {
    private Integer id;
    private Integer machineId;
    private String machineName;
    private String failureDetail;
    private String failureStart;
    private String failureEnd;
    private String inactivityTime;
    private String failureSolution;
    private String userName;
    private String note;
}
