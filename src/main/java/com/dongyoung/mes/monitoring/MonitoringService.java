package com.dongyoung.mes.monitoring;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.monitoring.dto.FacilityStatusRes;
import com.dongyoung.mes.monitoring.dto.KpiRes;
import com.dongyoung.mes.monitoring.dto.ProductionStatusRes;
import com.dongyoung.mes.monitoring.dto.StockStatusRes;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MonitoringService {
    private final MonitoringMapper monitoringMapper;
    private final AuthorizationChecker authorizationChecker;

    // 생산현황 모니터링
    @Transactional
    public List<ProductionStatusRes> getProductionStatus(){

        boolean isRole = authorizationChecker.hasPermission(24, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("생산현황 정보를 조회할 권한이 없습니다.");
        }

        return monitoringMapper.getProductionStatus();
    }

    // 설비상태 모니터링
    @Transactional
    public List<FacilityStatusRes> getFacilityStatus(){

        boolean isRole = authorizationChecker.hasPermission(25, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("설비상태 정보를 조회할 권한이 없습니다.");
        }

        return monitoringMapper.getFacilityStatus(); }

    // 재고현황 모니터링
    @Transactional
    public List<StockStatusRes> getStockStatus() {

        boolean isRole = authorizationChecker.hasPermission(26, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("재고현황 정보를 조회할 권한이 없습니다.");
        }

        List<StockStatusRes> stockStatusResList = monitoringMapper.getStockStatus();
        for(StockStatusRes res : stockStatusResList) {
            Double width = res.getWidth();
            Double height = res.getHeight();
            Double depth = res.getDepth();
            String spec = String.format("%.2f", width) + " * " + String.format("%.2f", height) + " * " + String.format("%.2f", depth);
            res.setSpec(spec);
        }
        return stockStatusResList;
    }

    // KPI
    @Transactional
    public List<KpiRes> getKpi(){

        boolean isRole = authorizationChecker.hasPermission(27, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("KPI 정보를 조회할 권한이 없습니다.");
        }

        return monitoringMapper.getKpi(); }
}
