package com.dongyoung.mes.production.sop;

import com.dongyoung.mes.production.sop.dto.SopReq;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sop")
@Tag(name = "표준운영절차")
public class SopController {
    private final SopService sopService;

    @PostMapping("/upsert")
    @Operation(summary = "등록 & 수정")
    public ResponseEntity<String> upsert(@RequestBody SopReq req) {
        try {
            sopService.upsert(req);
            return ResponseEntity.ok("등록 & 수정 완료");
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "삭제")
    public ResponseEntity<String> delete(@PathVariable("id") Integer id) {
        try {
            sopService.delete(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/getSopList")
    @Operation(summary = "조회")
    public ResponseEntity<?> getSopList() {
        try {
            return ResponseEntity.ok(sopService.getSopList());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
