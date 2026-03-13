package com.dongyoung.mes.system.profile;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/system/profile")
@RequiredArgsConstructor
@Tag(name = "사용자개인관리")
public class ProfileController {

    // 시스템 < 사용자 개인관리

    private final ProfileService profileService;

    // 📂 개인정보 조회
    @GetMapping
    public ResponseEntity<ProfileDTO.ResponseDTO> getProfiles() {
        ProfileDTO.ResponseDTO results = profileService.getProfiles();
        return ResponseEntity.ok(results);
    }

    // 📂 수정
    @PatchMapping("/update/{userId}")
    public ResponseEntity<String> updateInfo(
            @PathVariable("userId") Integer userId,
            @RequestBody ProfileDTO.RequestDTO request
    ) {
        try {
            profileService.updateInfo(userId, request);
            return ResponseEntity.ok("데이터가 수정되었습니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생: " + e.getMessage());
        }
    }

    // 📂 비밀번호 변경
    @PatchMapping("/password/{userId}")
    public ResponseEntity<String> changePW(
            @PathVariable("userId") Integer userId,
            @RequestBody PasswordDTO request
    ) {
        try {
            profileService.changePW(userId, request);
            return ResponseEntity.ok("데이터가 수정되었습니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생: " + e.getMessage());
        }
    }

}
