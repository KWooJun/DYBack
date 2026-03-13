package com.dongyoung.mes.monitoring.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacilityStatusRes {
    private String machineName;
    private Double temperature;
    private Double powerValue;
    private String status;
    private String activityTime;
    private Double pressure;
    private String inactivityTime;
}
