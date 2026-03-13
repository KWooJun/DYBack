package com.dongyoung.mes.baseInfo.CommonCategory.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdCommCategoryReq {
    private Integer id;
    private String categoryName;
    @JsonIgnore
    private Integer userId;
    private int isUsed;
}
