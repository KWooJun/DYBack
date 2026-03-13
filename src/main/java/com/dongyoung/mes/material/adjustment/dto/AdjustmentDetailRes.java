package com.dongyoung.mes.material.adjustment.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdjustmentDetailRes {

    // 조정 이력 정보
    private Integer id;
    private Integer stockItemId;
    private Double beforeAmount;
    private Double changeAmount;
    private String changeReason;
    private String note;
    private String userName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdAt;
}
