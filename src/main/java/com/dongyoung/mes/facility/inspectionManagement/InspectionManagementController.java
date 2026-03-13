package com.dongyoung.mes.facility.inspectionManagement;

import com.dongyoung.mes.facility.inspectionManagement.dto.IMReq;
import com.dongyoung.mes.system.entity.UserEntity;
import com.dongyoung.mes.system.repository.UserRepository;
import com.google.api.Http;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/inspectionManagement")
@Tag(name = "점검 관리")
public class InspectionManagementController {
    private final InspectionManagementService inspectionManagementService;
    private final UserRepository userRepository;

    @PostMapping("/upsert")
    @Operation(summary = "등록 & 수정")
    public ResponseEntity<String> upsert(HttpServletResponse response,
                                         @AuthenticationPrincipal UserDetails userDetails,
                                         @RequestBody IMReq req) {
        try {
            UserEntity user = userRepository.findById(Integer.valueOf(userDetails.getUsername())).orElseThrow();
            req.setUserName(user.getUserName());
            inspectionManagementService.upsert(response, req);
            return ResponseEntity.ok("수정 & 삭제 완료");
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "삭제")
    public ResponseEntity<String> delete(@PathVariable("id") Integer id) {
        try {
            inspectionManagementService.delete(id);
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

    @GetMapping("/getMachineList")
    @Operation(summary = "설비 조회")
    public ResponseEntity<?> getMachineList() {
        try {
            return ResponseEntity.ok(inspectionManagementService.getMachineList());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/getInspectionList/{machineId}")
    @Operation(summary = "상세 조회")
    public ResponseEntity<?> getInspectionList(@PathVariable("machineId") Integer machineId) {
        try {
            return ResponseEntity.ok(inspectionManagementService.getInspectionList(machineId));
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch(BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
