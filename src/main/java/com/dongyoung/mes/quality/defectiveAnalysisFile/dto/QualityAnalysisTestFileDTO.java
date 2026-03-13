package com.dongyoung.mes.quality.defectiveAnalysisFile.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QualityAnalysisTestFileDTO {
    private Integer id;
    private Integer qualityTestId;
    private String fileName;
    private String fileAddress;
    private String fileSize;
    private String createdAt;
}
