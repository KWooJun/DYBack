package com.dongyoung.mes.energy;

import com.dongyoung.mes.energy.dto.AiReq;
import com.dongyoung.mes.energy.dto.TotalReq;
import com.google.api.Http;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/energy")
@Tag(name = "전력")
public class EnergyController {
    private final EnergyService energyService;

    @PostMapping("/update")
    @Operation(summary = "종합전력 수정")
    public ResponseEntity<String> update(@RequestBody TotalReq req) {
        try {
            energyService.updateTotal(req);
            return ResponseEntity.ok("수정 완료");
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch(BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/deleteTotal/{id}")
    @Operation(summary = "종합전력 비고 삭제")
    public ResponseEntity<String> delete(@PathVariable("id") Integer id) {
        try {
            energyService.deleteTotal(id);
            return ResponseEntity.ok("비고 삭제 완료");
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch(BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/getTotalList")
    @Operation(summary = "종합전력 조회")
    public ResponseEntity<?> getTotalList() {
        try {
            return ResponseEntity.ok(energyService.getTotalList());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/getPeriodList")
    @Operation(summary = "기간별 전력 조회")
    public ResponseEntity<?> getPeriodList() {
        try {
            return ResponseEntity.ok(energyService.getPeriodList());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/getFacilityList")
    @Operation(summary = "설비별 전력 조회 실시간 값 추가 필요")
    // 실시간 값 추가 필요
    public ResponseEntity<?> getFacilityList() {
        try {
            return ResponseEntity.ok(energyService.getFacilityList());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @PostMapping("/updateAi")
    @Operation(summary = "AI 전력 수정")
    public ResponseEntity<String> updateAi(@RequestBody AiReq req) {
        try {
            energyService.updateAi(req);
            return ResponseEntity.ok("수정 완료");
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch(BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/deleteAi/{id}")
    @Operation(summary = "AI 전력 비고 삭제")
    public ResponseEntity<String> deleteAi(@PathVariable("id") Integer id) {
        try {
            energyService.deleteAi(id);
            return ResponseEntity.ok("비고 삭제 완료");
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch(BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/getAiList")
    @Operation(summary = "AI 전력 조회")
    public ResponseEntity<?> getAiList() {
        try {
            return ResponseEntity.ok(energyService.getAiList());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
