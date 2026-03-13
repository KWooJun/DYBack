package com.dongyoung.mes.system.user_add;


import com.dongyoung.mes.system.user_add.dto.UserDTO;
import com.dongyoung.mes.system.user_add.dto.UserInfoDTO;
import com.dongyoung.mes.system.user_add.dto.UserListDTO;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/user")
@RequiredArgsConstructor
@Tag(name = "사용자 등록")
public class UserController {

    // 시스템 < 사용자등록

    private final UserService userService;

    // 📂 전체조회
    @GetMapping("/all")
    public ResponseEntity<List<UserListDTO>> getAllUser() {
        List<UserListDTO> results = userService.getAllUser();
        return ResponseEntity.ok(results);
    }

    // 📂 특정 사용자 조회
    @GetMapping("/detail/{id}")
    public ResponseEntity<UserInfoDTO> getUserInfo(@PathVariable Integer id) {
        UserInfoDTO results = userService.getUserInfo(id);
        return ResponseEntity.ok(results);
    }

    // 📂 등록+수정
    @PostMapping("/upsert")
    public ResponseEntity<String> upsertUser(
            @RequestBody UserDTO request
    ) {
        try {
            userService.upsertUser(request);
            return ResponseEntity.ok("등록되었습니다.");
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("이미 사용 중인 아이디입니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생: " + e.getMessage());
        }
    }


    // 📂 삭제
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable("id") int id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok("해당 회원이 삭제되었습니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("해당 데이터를 찾을 수 없습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    // 유저 전체 뽑아오기
//    @GetMapping("/getUserDropbox")
//    public ResponseEntity<?> getUserDropbox() {
//        try {
//            List<UserDropDTO> results = userService.getUserDropbox();
//            return ResponseEntity.ok(results);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
//        }
//    }


}
