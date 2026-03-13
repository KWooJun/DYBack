package com.dongyoung.mes.energy.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AiRes {
    private Integer id;
    private String createdAt;
    private String machineName;
    private Double aiPower;
    private Double powerValue;
    private Double prevPowerValue;
    private Double powerDiff;
    private Double r2data;
    private String note;
}
