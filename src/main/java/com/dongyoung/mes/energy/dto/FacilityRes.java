package com.dongyoung.mes.energy.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacilityRes {
    private String createdAt;
    private Double cncPower;
    private Double injectionPower;
    private Double windPower;
    private Double totalPower;
}
