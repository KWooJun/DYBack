package com.dongyoung.mes.facility.facilityRegistration;

import com.dongyoung.mes.facility.facilityRegistration.dto.RegistrationReq;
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
@RequestMapping("/facilityRegistration")
@Tag(name = "설비 등록")
public class FacilityRegistrationController {
    private final FacilityRegistrationService facilityRegistrationService;

    @PostMapping("/upsert")
    @Operation(summary = "등록 & 수정")
    public ResponseEntity<String> upsert(@RequestBody RegistrationReq req) {
        try {
            facilityRegistrationService.upsert(req);
            return ResponseEntity.ok("등록 & 수정 완료");
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "삭제")
    public ResponseEntity<String> delete(@PathVariable("id") Integer id) {
        try {
            facilityRegistrationService.delete(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch(BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/getFacilityList")
    @Operation(summary = "조회")
    public ResponseEntity<?> getFacilityList() {
        try {
            return ResponseEntity.ok(facilityRegistrationService.getFacilityList());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
