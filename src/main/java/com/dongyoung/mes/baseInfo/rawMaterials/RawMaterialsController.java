package com.dongyoung.mes.baseInfo.rawMaterials;


import com.dongyoung.mes.baseInfo.rawMaterials.dto.InsRawMaterialsReq;
import com.dongyoung.mes.baseInfo.rawMaterials.dto.UpdRawMaterialsReq;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/rawMaterials")
@Tag(name = "원자재 등록")
public class RawMaterialsController {
    private final RawMaterialsService rawMaterialsService;

    @PostMapping
    @Operation(summary = "원자재 등록")
    public ResponseEntity<String> InsRawMaterials(@RequestBody InsRawMaterialsReq req){
        try {
            rawMaterialsService.InsRawMaterials(req);
            return ResponseEntity.ok("등록 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @PutMapping
    @Operation(summary = "원자재 수정")
    public ResponseEntity<String> UpdRawMaterials(@RequestBody UpdRawMaterialsReq req){
        try {
            rawMaterialsService.UpdRawMaterials(req);
            return ResponseEntity.ok("수정 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @GetMapping
    @Operation(summary = "원자재 조회")
    public ResponseEntity<?> SelRawMaterials(){
        try {
            return ResponseEntity.ok(rawMaterialsService.SelRawMaterials());
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @PutMapping("/{id}")
    @Operation(summary = "원자재 삭제")
    public ResponseEntity<String> DelRawMaterials(@PathVariable("id") int id){
        try {
            rawMaterialsService.DelRawMaterials(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @GetMapping("/materialName")
    @Operation(summary = "원자재 품목 조회")
    public ResponseEntity<?> SelCategoryName(){
        try {
            return ResponseEntity.ok(rawMaterialsService.SelMaterialName());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
