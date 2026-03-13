package com.dongyoung.mes.system.group_role;

import com.dongyoung.mes.system.group.GroupRoleDTO;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/groupRole")
@RequiredArgsConstructor
@Tag(name = "그룹권한")
public class GroupRoleController {

    // TODO :: 시스템 < 그룹 권한 설정

    private final GroupRoleService groupRoleService;

    // 📂 특정 그룹의 모든 권한 조회
    @GetMapping("/{groupId}")
    public ResponseEntity<List<GroupRoleDTO.ResponseDTO>> getAllGroupRole(@PathVariable("groupId") Integer groupId) {
        List<GroupRoleDTO.ResponseDTO> results = groupRoleService.getAllGroupRole(groupId);
        return ResponseEntity.ok(results);
    }

    // 📂 등록+수정
    @PostMapping("/upsert")
    public ResponseEntity<String> upsertUser(
            @RequestBody List<GroupRoleDTO.RequestDTO> request
    ) {
        try {
            groupRoleService.upsertUser(request);
            return ResponseEntity.ok("등록되었습니다.");
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생: " + e.getMessage());
        }
    }

}
