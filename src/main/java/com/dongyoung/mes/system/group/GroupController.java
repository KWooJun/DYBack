package com.dongyoung.mes.system.group;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/group")
@RequiredArgsConstructor
@Tag(name = "그룹 등록")
public class GroupController {

    //  시스템 < 그룹등록

    private final GroupService groupService;

    // 📂 전체조회
    @GetMapping("/all")
    public ResponseEntity<List<GroupDTO>> getAllGroup() {
        List<GroupDTO> results = groupService.getAllGroup();
        return ResponseEntity.ok(results);
    }

    // 📂 등록+수정
    @PostMapping("/upsert")
    public ResponseEntity<String> upsertGroup(
            @RequestBody GroupDTO request
    ) {
        try {
            groupService.upsertGroup(request);
            return ResponseEntity.ok("새로운 그룹이 등록되었습니다.");
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("이미 사용 중인 그룹명입니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생: " + e.getMessage());
        }
    }


    // 📂 삭제
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable("id") int id) {
        try {
            groupService.deleteGroup(id);
            return ResponseEntity.ok("해당 그룹이 삭제되었습니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("해당 데이터를 찾을 수 없습니다.");
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
