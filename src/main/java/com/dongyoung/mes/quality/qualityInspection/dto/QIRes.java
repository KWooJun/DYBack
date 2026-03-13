package com.dongyoung.mes.quality.qualityInspection.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QIRes {
    private Integer id;
    private String testSerialNumber;
    private String analysisDate;
    private String workSerialNumber;
    private String productName;
    private Double width;
    private Double depth;
    private Double height;
    private String productionUnit;
    private String userName;
    private Double inspectionTemperature;
    private Double inspectionPressure;
    private Double inspectionWeight;
    private String inspectionVisual;
    private String analysisResults;
    private String analysisNote;
    private String spec;
}
