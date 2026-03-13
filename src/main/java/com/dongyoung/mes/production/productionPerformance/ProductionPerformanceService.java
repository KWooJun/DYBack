package com.dongyoung.mes.production.productionPerformance;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.production.productionPerformance.dto.ProductionPerformanceRes;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductionPerformanceService {
    private final ProductionPerformanceMapper productionPerformanceMapper;
    private final AuthorizationChecker authorizationChecker;

    public List<ProductionPerformanceRes> getProductionPerformanceList(){
        boolean isRole = authorizationChecker.hasPermission(7, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("생산실적을 조회할 권한이 없습니다.");
        }
        List<ProductionPerformanceRes> list = productionPerformanceMapper.SelProductionPerformance();
        for (ProductionPerformanceRes res : list) {
            String spec = String.format(res.getWidth() + " * " + res.getHeight() + " * " + res.getDepth());
            res.setSpec(spec);
        }
        return list;
    }

}
