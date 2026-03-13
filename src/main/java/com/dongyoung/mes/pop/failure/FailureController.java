package com.dongyoung.mes.pop.failure;

import com.dongyoung.mes.pop.failure.dto.FailureReq;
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
@RequestMapping("/failure")
@Tag(name = "POP 불량비가동 등록")
public class FailureController {
    private final FailureService failureService;
    private final UserRepository userRepository;

    @PostMapping("/upsert")
    @Operation(summary = "등록 & 수정")
    public ResponseEntity<String> upsert(HttpServletResponse response,
                                         @AuthenticationPrincipal UserDetails userDetails,
                                         @RequestBody FailureReq req) {
        try {
            UserEntity user = userRepository.findById(Integer.valueOf(userDetails.getUsername())).orElseThrow();
            req.setUserName(user.getUserName());
            failureService.upsert(response, req);
            return ResponseEntity.ok("등록 & 수정 완료");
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
            failureService.delete(id);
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

    @GetMapping("/getFailureList")
    @Operation(summary = "조회")
    public ResponseEntity<?> getFailureList() {
        try {
            return ResponseEntity.ok(failureService.getFailureList());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
