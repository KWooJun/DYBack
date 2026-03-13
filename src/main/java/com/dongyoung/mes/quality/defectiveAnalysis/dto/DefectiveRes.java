package com.dongyoung.mes.quality.defectiveAnalysis.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DefectiveRes {
    private Integer id;
    private String analysisDate;
    private String workSerialNumber;
    private String productName;
    private Double width;
    private Double depth;
    private Double height;
    private String unit;
    private String defectType;
    private String badPercent;
    private String defectReason;
    private String userName;
    private String analysisNote;
    private String spec;

    // 파일
    private String fileIds;
    private String fileNames;
    private List<Integer> fileId;
    private List<String> fileName;
}
