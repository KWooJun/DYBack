package com.dongyoung.mes.baseInfo.CommonCategory.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InsCommonCategoryReq {
    private int parentId;
    private int userId;
    private String categoryName;
}
