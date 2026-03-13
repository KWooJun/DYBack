package com.dongyoung.mes.quality.qualityInspection.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRes {
    private Integer id;
    private String productName;
    private String spec;
    private String workSerialNumber;
    private Double width;
    private Double depth;
    private Double height;
}
