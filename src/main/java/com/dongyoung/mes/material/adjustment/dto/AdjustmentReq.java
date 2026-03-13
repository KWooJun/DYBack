package com.dongyoung.mes.material.adjustment.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdjustmentReq {
    private Integer Id;
    private Integer stockItemId;
    private Double changeAmount;
    private String changeReason;
    private String note;

    @JsonIgnore
    private String userName;
}
