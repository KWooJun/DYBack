package com.dongyoung.mes.quality.qualityHistory.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QualityRes {
    private Integer id;
    private String workSerialNumber;
    private String productName;
    private Double width;
    private Double depth;
    private Double height;
}
