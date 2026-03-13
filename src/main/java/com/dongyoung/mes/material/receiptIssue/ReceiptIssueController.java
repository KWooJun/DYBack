package com.dongyoung.mes.material.receiptIssue;

import com.dongyoung.mes.material.receiptIssue.dto.ReceiptIssueReq;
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
@RequestMapping("/receiptIssue")
@Tag(name = "자재입고/불출")
public class ReceiptIssueController {
    private final ReceiptIssueService receiptIssueService;
    private final UserRepository userRepository;

    // 등록 & 수정
    @PostMapping("/upsert")
    @Operation(summary = "등록 & 수정")
    public ResponseEntity<String> upsert(HttpServletResponse response,
                                         @AuthenticationPrincipal UserDetails userDetails,
                                         @RequestBody ReceiptIssueReq req) {
        try {
            UserEntity user = userRepository.findById(Integer.valueOf(userDetails.getUsername())).orElseThrow();
            req.setUserName(user.getUserName());
            receiptIssueService.upsert(response, req);
            return ResponseEntity.ok("등록 & 수정 완료");
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch(BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    // 삭제
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "삭제")
    public ResponseEntity<String> delete(@PathVariable("id") Integer id) {
        try {
            receiptIssueService.delete(id);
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

    // 조회
    @GetMapping("/getInOutList")
    @Operation(summary = "조회")
    public ResponseEntity<?> getInOutList() {
        try {
            return ResponseEntity.ok(receiptIssueService.getInOutList());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
