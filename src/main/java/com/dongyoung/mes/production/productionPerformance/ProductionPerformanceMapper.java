package com.dongyoung.mes.production.productionPerformance;


import com.dongyoung.mes.production.productionPerformance.dto.ProductionPerformanceRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductionPerformanceMapper {
    List<ProductionPerformanceRes> SelProductionPerformance();
}
