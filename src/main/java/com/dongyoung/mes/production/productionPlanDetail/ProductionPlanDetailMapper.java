package com.dongyoung.mes.production.productionPlanDetail;


import com.dongyoung.mes.production.productionPlanDetail.dto.SelProductionDetailRes;
import com.dongyoung.mes.production.productionPlanDetail.dto.SelProducts;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductionPlanDetailMapper {
    List<SelProductionDetailRes> SelProductionDetail(Integer productionPlanId);
    List<SelProducts> SelProducts();
}
