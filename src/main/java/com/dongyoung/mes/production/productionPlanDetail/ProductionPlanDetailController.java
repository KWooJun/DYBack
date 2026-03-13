package com.dongyoung.mes.production.productionPlanDetail;


import com.dongyoung.mes.production.productionPlanDetail.dto.ProductionPlanDetailReq;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/productionPlanDetail")
public class ProductionPlanDetailController {
    private final ProductionPlanDetailService productionPlanDetailService;

    @PostMapping
    @Operation(summary = "생산계획 상세 등록")
    public ResponseEntity<?> productionPlanDetail(HttpServletResponse response,
                                                  @AuthenticationPrincipal UserDetails userDetails,
                                                  @RequestBody ProductionPlanDetailReq req){
        try {
            req.setUserId(Integer.parseInt(userDetails.getUsername()));
            productionPlanDetailService.upsertProductionPlanDetail(req);
            return ResponseEntity.ok("등록 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "생산계획 상세 삭제")
    public ResponseEntity<?> delete(@PathVariable("id") Integer id){
        try {
            productionPlanDetailService.delete(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("서버 오류 발생");
        }
    }

    @GetMapping
    @Operation(summary = "생산계획 상세 조회")
    public ResponseEntity<?> productionPlanDetailList(Integer productionPlanId){
        try {
            return ResponseEntity.ok(productionPlanDetailService.getProductionPlanDetailList(productionPlanId));
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/product")
    @Operation(summary = "품목 조회")
    public ResponseEntity<?> productList(){
        try {
            return ResponseEntity.ok(productionPlanDetailService.SelProducts());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
