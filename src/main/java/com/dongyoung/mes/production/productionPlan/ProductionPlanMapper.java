package com.dongyoung.mes.production.productionPlan;


import com.dongyoung.mes.production.productionPlan.dto.ProductionPlanRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductionPlanMapper {
    List<ProductionPlanRes> SelProductionPlan();
}
