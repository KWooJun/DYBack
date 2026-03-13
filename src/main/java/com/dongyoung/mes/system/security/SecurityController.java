package com.dongyoung.mes.system.security;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/security")
@RequiredArgsConstructor
@Tag(name = "시스템 보안")
public class SecurityController {

    // 시스템 < 시스템보안

    private final SecurityService securityService;

    // 📂 전체조회
    @GetMapping("/all")
    public ResponseEntity<List<SecurityListDTO>> getList() {
        List<SecurityListDTO> results = securityService.getList();
        return ResponseEntity.ok(results);
    }

    // 📂 특정 id 조회
    // id = user id
    @GetMapping("/{id}")
    public ResponseEntity<SecurityDTO.ResponseDTO> getData(@PathVariable Integer id) {
        SecurityDTO.ResponseDTO results = securityService.getData(id);
        return ResponseEntity.ok(results);
    }

    // 📂 수정
    @PatchMapping("/update/{id}")
    public ResponseEntity<String> updateSecurity(
            @PathVariable Integer id,
            @RequestBody SecurityDTO.RequestDTO request
    ) {
        try {
            securityService.updateSecurity(id, request);
            return ResponseEntity.ok("데이터가 수정되었습니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생: " + e.getMessage());
        }
    }

    // 📂 비밀번호 초기화
    @PostMapping("/resetPw/{id}")
    public ResponseEntity<String> resetPw(
            @PathVariable Integer id
    ) {
        try {
            securityService.resetPw(id);
            return ResponseEntity.ok("비밀번호가 초기화되었습니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생: " + e.getMessage());
        }
    }


}
