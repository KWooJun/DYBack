package com.dongyoung.mes.quality.qualityInspection.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QIReq {
    private Integer id;
    private String analysisDate;
    private String workSerialNumber;
    private Double inspectionTemperature;
    private Double inspectionPressure;
    private Double inspectionWeight;
    private String inspectionVisual;
    private String analysisResults;
    private String analysisNote;

    @JsonIgnore
    private String userName;
}
