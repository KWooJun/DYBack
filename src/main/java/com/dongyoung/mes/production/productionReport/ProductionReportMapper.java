package com.dongyoung.mes.production.productionReport;

import com.dongyoung.mes.production.productionReport.dto.ProductionReportRes;
import com.dongyoung.mes.production.productionReport.dto.SelCommonCategoryRes;
import com.dongyoung.mes.production.productionReport.dto.SelProductionPlanRes;
import com.dongyoung.mes.production.productionReport.dto.SelStockRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductionReportMapper {
    List<ProductionReportRes> SelProductionReport();
    List<SelProductionPlanRes> SelProductionPlan();
    List<SelCommonCategoryRes> SelCommonCategory();
    List<SelStockRes> SelStock();
}
