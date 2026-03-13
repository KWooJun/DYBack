package com.dongyoung.mes.system.user_role;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/userRole")
@RequiredArgsConstructor
@Tag(name = "사용자 권한")
public class UserRoleController {

    // 시스템 < 사용자 그룹권한관리

    private final UserRoleService userRoleService;

    // 📂 개인 권한 조회
    @GetMapping()
    public ResponseEntity<List<UserRoleDTO.ResponseDTO>> getAllGroupRole() {
        List<UserRoleDTO.ResponseDTO> results = userRoleService.getUserPersonalRoles();
        return ResponseEntity.ok(results);
    }

    // 📂 등록+수정
    @PostMapping("/upsert")
    public ResponseEntity<String> upsertUser(HttpServletResponse response,
                                            @AuthenticationPrincipal UserDetails userDetails,
                                            @RequestBody List<UserRoleDTO.RequestDTO> request
    ) {
        try {
            Integer userId = Integer.parseInt(userDetails.getUsername());
            userRoleService.upsertUserPersonalRoles(response, userId, request);
            return ResponseEntity.ok("등록되었습니다.");
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생: " + e.getMessage());
        }
    }

}
