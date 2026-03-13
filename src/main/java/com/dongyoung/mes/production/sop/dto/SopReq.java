package com.dongyoung.mes.production.sop.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SopReq {
    private Integer id;
    private String sopCode;
    private String sopName;
    private String version;
    private Boolean isUsed;
    private String note;

    // 파일
    private List<Integer> fileIds;
    private List<Integer> keepFileIds;
}
