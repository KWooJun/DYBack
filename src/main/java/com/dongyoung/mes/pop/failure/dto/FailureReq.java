package com.dongyoung.mes.pop.failure.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FailureReq {
    private Integer id;
    private Integer machineId;
    private String failureDetail;
    private String failureStart;
    private String failureEnd;
    private String failureSolution;
    private String note;

    @JsonIgnore
    private String userName;
}