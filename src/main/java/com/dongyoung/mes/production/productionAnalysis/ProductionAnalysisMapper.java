package com.dongyoung.mes.production.productionAnalysis;


import com.dongyoung.mes.production.productionAnalysis.dto.ProductionAnalysisDetailReq;
import com.dongyoung.mes.production.productionAnalysis.dto.ProductionAnalysisDetailRes;
import com.dongyoung.mes.production.productionAnalysis.dto.ProductionAnalysisRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductionAnalysisMapper {
    List<ProductionAnalysisRes> SelProductionAnalysis();
    List<ProductionAnalysisDetailRes> getDailyProductionPlan(Integer id);
}
