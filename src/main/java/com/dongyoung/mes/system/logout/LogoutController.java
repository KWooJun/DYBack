package com.dongyoung.mes.system.logout;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "로그아웃")
public class LogoutController {

    // 로그아웃

    private final LogoutService logoutService;

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestBody LogoutDTO request) {
        logoutService.logout(request.getRefreshToken());
        return ResponseEntity.ok("로그아웃이 완료되었습니다.");
    }
}
