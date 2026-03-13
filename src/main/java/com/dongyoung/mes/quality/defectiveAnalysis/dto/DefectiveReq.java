package com.dongyoung.mes.quality.defectiveAnalysis.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DefectiveReq {
    private Integer id;
    private String defectType;
    private String defectReason;
    private String analysisNote;

    @JsonIgnore
    private String userName;

    // 파일
    private List<Integer> fileIds;
    private List<Integer> keepFileIds;
}
