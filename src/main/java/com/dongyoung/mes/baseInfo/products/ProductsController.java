package com.dongyoung.mes.baseInfo.products;


import com.dongyoung.mes.baseInfo.products.dto.InsProductReq;
import com.dongyoung.mes.baseInfo.products.dto.UpdProductReq;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/products")
@Tag(name = "제품마스터")
public class ProductsController {
    private final ProductsService productsService;

    @PostMapping
    @Operation(summary = "제품마스터 등록")
    public ResponseEntity<String> postProducts(@RequestBody InsProductReq req){
        try {
            productsService.postProducts(req);
            return ResponseEntity.ok("등록 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @PutMapping
    @Operation(summary = "제품마스터 수정")
    public ResponseEntity<String> putProducts(@RequestBody UpdProductReq req){
        try {
            productsService.putProducts(req);
            return ResponseEntity.ok("수정 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }

    }

    @GetMapping
    @Operation(summary = "제품마스터 조회")
    public ResponseEntity<?> selProducts(){
        try {
            return ResponseEntity.ok(productsService.selProducts());
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "제품마스터 삭제")
    public ResponseEntity<String> delProducts(@PathVariable("id") int id){
        try {
            productsService.DelProducts(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("categoryName")
    @Operation(summary = "품목 조회")
    public ResponseEntity<?> selCategoryName(){
        try {
            return ResponseEntity.ok(productsService.SelCategoryName());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @GetMapping("materialsName")
    @Operation(summary = "원자재 조회")
    public ResponseEntity<?> selMaterialsName(){
        try {
            return ResponseEntity.ok(productsService.SelMaterialsName());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
