package com.dongyoung.mes.monitoring;

import com.dongyoung.mes.monitoring.dto.FacilityStatusRes;
import com.dongyoung.mes.monitoring.dto.KpiRes;
import com.dongyoung.mes.monitoring.dto.ProductionStatusRes;
import com.dongyoung.mes.monitoring.dto.StockStatusRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MonitoringMapper {
    // 생산현황 모니터링
    List<ProductionStatusRes> getProductionStatus();

    // 설비상태 모니터링
    List<FacilityStatusRes> getFacilityStatus();

    // 재고현황 모니터링
    List<StockStatusRes> getStockStatus();

    // KPI
    List<KpiRes> getKpi();
}
