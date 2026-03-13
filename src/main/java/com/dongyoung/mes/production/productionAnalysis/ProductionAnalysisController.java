package com.dongyoung.mes.production.productionAnalysis;


import com.dongyoung.mes.production.productionAnalysis.dto.NoteReq;
import com.dongyoung.mes.production.productionAnalysis.dto.ProductionAnalysisDetailReq;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/productionAnalysis")
@Tag(name = "생산성과 분석")
public class ProductionAnalysisController {
    private final ProductionAnalysisService productionAnalysisService;

    @GetMapping
    @Operation(summary = "생산성과 분석 조회")
    public ResponseEntity<?> getProductionAnalysisList(){
        try {
            return ResponseEntity.ok(productionAnalysisService.getProductionAnalysisList());
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/Detail/{id}")
    @Operation(summary = "생산성과 분석 상세 조회")
    public ResponseEntity<?> getDailyProductionAnalysisList(@PathVariable("id") Integer id){
        try {
            return ResponseEntity.ok(productionAnalysisService.getDailyProductionPlan(id));
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @PostMapping
    @Operation(summary = "생산성과 비고 등록")
    public ResponseEntity<?> productionAnalysis(@RequestBody NoteReq req){
        try {
            productionAnalysisService.upsertNote(req);
            return ResponseEntity.ok("등록 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "생산성과 비고 삭제")
    public ResponseEntity<?> delete(@PathVariable("id") Integer id){
        try {
            productionAnalysisService.deleteNote(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
