package com.dongyoung.mes.monitoring;

import com.google.api.Http;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/monitoring")
@Tag(name = "모니터링")
public class MonitoringController {
    private final MonitoringService monitoringService;

    @GetMapping("/productionStatus")
    @Operation(summary = "생산현황 모니터링")
    public ResponseEntity<?> getProductionStatus(){
        try {
            return ResponseEntity.ok(monitoringService.getProductionStatus());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/facilityStatus")
    @Operation(summary = "설비상태 모니터링")
    public ResponseEntity<?> getFacilityStatus() {
        try {
            return ResponseEntity.ok(monitoringService.getFacilityStatus());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/stockStatus")
    @Operation(summary = "재고현황 모니터링")
    public ResponseEntity<?> getStockStatus() {
        try {
            return ResponseEntity.ok(monitoringService.getStockStatus());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/Kpi")
    @Operation(summary = "KPI")
    public ResponseEntity<?> getKpi() {
        try {
            return ResponseEntity.ok(monitoringService.getKpi());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
