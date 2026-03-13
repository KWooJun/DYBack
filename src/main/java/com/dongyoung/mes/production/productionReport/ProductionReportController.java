package com.dongyoung.mes.production.productionReport;


import com.dongyoung.mes.production.productionReport.dto.ProductionReportReq;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/productionReport")
@Tag(name = "생산일보")
public class ProductionReportController {
    private final ProductionReportService productionReportService;

    @PutMapping
    @Operation(summary = "생산일보 등록")
    public ResponseEntity<?> productionReport(@RequestBody ProductionReportReq req){
        try {
            productionReportService.updateProductionReport(req);
            return ResponseEntity.ok("등록 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "생산일보 삭제")
    public ResponseEntity<?> delete(@PathVariable("id") Integer id){
        try {
            productionReportService.delete(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping
    @Operation(summary = "생산일보 조회")
    public ResponseEntity<?> productionReportList(){
        try {
            return ResponseEntity.ok(productionReportService.getProductionReportList());
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/planList")
    @Operation(summary = "계획번호 조회")
    public ResponseEntity<?> productionPlanList(){
        try {
            return ResponseEntity.ok(productionReportService.getProductionPlanList());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @GetMapping("/common")
    @Operation(summary = "작업유형 조회")
    public ResponseEntity<?> productionReportCommonList(){
        try {
            return ResponseEntity.ok(productionReportService.getCommonCategoryList());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @GetMapping("/stock")
    @Operation(summary = "재고 조회")
    public ResponseEntity<?> productionReportStockList(){
        try {
            return ResponseEntity.ok(productionReportService.getStockList());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
