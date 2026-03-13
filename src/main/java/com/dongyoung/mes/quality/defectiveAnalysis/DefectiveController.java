package com.dongyoung.mes.quality.defectiveAnalysis;

import com.dongyoung.mes.quality.defectiveAnalysis.dto.DefectiveReq;
import com.dongyoung.mes.system.entity.UserEntity;
import com.dongyoung.mes.system.repository.UserRepository;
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
@RequestMapping("/defective")
@Tag(name = "불량분석")
public class DefectiveController {
    private final DefectiveService defectiveService;
    private final UserRepository userRepository;

    @PostMapping("/update")
    @Operation(summary = "수정")
    public ResponseEntity<String> updateDefective(HttpServletResponse response,
                                                  @AuthenticationPrincipal UserDetails userDetails,
                                                  @RequestBody DefectiveReq req){
        try {
            UserEntity user = userRepository.findById(Integer.valueOf(userDetails.getUsername())).orElseThrow();
            req.setUserName(user.getUserName());
            defectiveService.update(req);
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

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "유형, 원인, 비고 삭제")
    public ResponseEntity<String> delete(@PathVariable("id") Integer id) {
        try {
            defectiveService.delete(id);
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

    @GetMapping("/getDefectiveList")
    @Operation(summary = "조회")
    public ResponseEntity<?> getDefectiveList() {
        try {
            return ResponseEntity.ok(defectiveService.getDefectiveList());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
