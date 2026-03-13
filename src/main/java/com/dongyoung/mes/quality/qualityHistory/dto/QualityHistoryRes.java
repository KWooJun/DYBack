package com.dongyoung.mes.quality.qualityHistory.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QualityHistoryRes {
    private Integer id;
    private String analysisDate;
    private String testSerialNumber;
    private String userName;
    private Double inspectionTemperature;
    private Double inspectionPressure;
    private Double inspectionWeight;
    private String inspectionVisual;
    private String analysisResults;
    private String analysisNote;
}
