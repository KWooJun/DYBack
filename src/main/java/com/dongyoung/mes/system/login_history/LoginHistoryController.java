package com.dongyoung.mes.system.login_history;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/login/history")
@RequiredArgsConstructor
@Tag(name = "사용 이력")
public class LoginHistoryController {

    // 시스템 < 사용이력관리

    private final LoginHistoryService loginHistoryService;

    // 📂 조회
    @GetMapping
    public ResponseEntity<List<LoginHistoryDTO>> getLogin(@RequestParam(required = false) Integer year) {
        List<LoginHistoryDTO> results = loginHistoryService.getLogin(year);
        return ResponseEntity.ok(results);
    }

    // 📂 조회- 상세정보
    @GetMapping("/detail/{userId}")
    public ResponseEntity<List<LoginHistoryDetailDTO>> getLoginDetail(
            @PathVariable("userId") Integer userId) {
        List<LoginHistoryDetailDTO> results = loginHistoryService.getLoginDetail(userId);
        return ResponseEntity.ok(results);
    }


}
