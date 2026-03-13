package com.dongyoung.mes.production.sop.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SopRes {
    private Integer id;
    private String sopCode;
    private String sopName;
    private String version;
    private Boolean isUsed;
    private String createdAt;
    private String note;

    // 파일
    private String fileIds;
    private String fileNames;
    private List<Integer> fileId;
    private List<String> fileName;
}
