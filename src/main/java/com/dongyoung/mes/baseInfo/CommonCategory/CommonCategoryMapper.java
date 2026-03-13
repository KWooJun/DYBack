package com.dongyoung.mes.baseInfo.CommonCategory;

import com.dongyoung.mes.baseInfo.CommonCategory.dto.InsCommonCategoryReq;
import com.dongyoung.mes.baseInfo.CommonCategory.dto.SelCommonCategoryRes;
import com.dongyoung.mes.baseInfo.CommonCategory.dto.UpdCommCategoryReq;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface CommonCategoryMapper {
    int InsCommonCategory(InsCommonCategoryReq req);
    int UpdCommonCategory(UpdCommCategoryReq req);
    List<SelCommonCategoryRes> SelCommonCategory();
    int UpdIsUsed(int id, int isUsed);
    int DelCommonCategory(int id);
}
