package com.dongyoung.mes.production.productionPerformance;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/productionPerformance")
@Tag(name = "기간별/제품별 생산실적 조회")
public class ProductionPerformanceController {
    private final ProductionPerformanceService productionPerformanceService;

    @GetMapping
    @Operation(summary = "기간별/제품별 생산실적 조회")
    public ResponseEntity<?> getProductionPerformanceList(){
        try {
            return ResponseEntity.ok(productionPerformanceService.getProductionPerformanceList());
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
