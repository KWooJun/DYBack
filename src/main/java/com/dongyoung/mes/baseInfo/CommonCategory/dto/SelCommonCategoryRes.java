package com.dongyoung.mes.baseInfo.CommonCategory.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SelCommonCategoryRes {
    private Integer id;
    private Integer parentId;
    private String userName;
    private String categoryName;
    private int isUsed;
    private String createdAt;
}
