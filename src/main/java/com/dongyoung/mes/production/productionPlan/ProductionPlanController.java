package com.dongyoung.mes.production.productionPlan;


import com.dongyoung.mes.production.productionPlan.dto.ProductionPlanReq;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/productionPlan")
public class ProductionPlanController {
    private final ProductionPlanService productionPlanService;

    @PostMapping
    @Operation(summary = "생산계획 등록 & 수정")
    public ResponseEntity<?> productionPlan(HttpServletResponse response,
                                                 @AuthenticationPrincipal UserDetails userDetails,
                                                 @RequestBody ProductionPlanReq req){
        try {
            req.setUserId(Integer.parseInt(userDetails.getUsername()));
            Integer id = productionPlanService.upsertProductionPlan(req);
            return ResponseEntity.ok(Map.of("id", id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "생산계획 삭제")
    public ResponseEntity<String> delete(@PathVariable("id") Integer id){
        try {
            productionPlanService.delete(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping
    @Operation(summary = "생산계획 조회")
    public ResponseEntity<?> productionPlanList(){
        try {
            return ResponseEntity.ok(productionPlanService.getProductionPlanList());
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
