package com.dongyoung.mes.energy.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TotalRes {
    private String createdAt;
    private String machineName;
    private Double powerValue;
    private Double diff;
    private String note;
}
