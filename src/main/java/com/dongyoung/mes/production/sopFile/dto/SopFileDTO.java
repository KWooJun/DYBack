package com.dongyoung.mes.production.sopFile.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SopFileDTO {
    private Integer id;
    private Integer proceduresId;
    private String fileName;
    private String fileAddress;
    private String fileSize;
    private String createdAt;
}
