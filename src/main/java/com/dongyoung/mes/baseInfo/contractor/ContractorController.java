package com.dongyoung.mes.baseInfo.contractor;


import com.dongyoung.mes.baseInfo.contractor.dto.InsContractorReq;
import com.dongyoung.mes.baseInfo.contractor.dto.UpdContractorReq;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/contractor")
@Tag(name = "거래처")
public class ContractorController {
    private final ContractorService contractorService;

    @PostMapping
    @Operation(summary = "거래처 등록")
    public ResponseEntity<String> InsContractor(@RequestBody InsContractorReq req){
        try {
            contractorService.InsContractor(req);
            return ResponseEntity.ok("등록 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @PutMapping
    @Operation(summary = "거래처 수정")
    public ResponseEntity<String> UpdContractor(@RequestBody UpdContractorReq req){
        try {
            contractorService.UpdContractor(req);
            return ResponseEntity.ok("수정 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @GetMapping
    @Operation(summary = "거래처 조회")
    public ResponseEntity<?> SelContractor(){
        try {
            return ResponseEntity.ok(contractorService.SelContractor());
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "거래처 삭제")
    public ResponseEntity<String> DelContractor(@PathVariable("id") int id){
        try {
            contractorService.DelContractor(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
