package com.dongyoung.mes.baseInfo.CommonCategory;


import com.dongyoung.mes.baseInfo.CommonCategory.dto.InsCommonCategoryReq;
import com.dongyoung.mes.baseInfo.CommonCategory.dto.UpdCommCategoryReq;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/commonCategory")
@Tag(name = "공통코드")
public class CommonCategoryController {
    private final CommonCategoryService commonCategoryService;

    @PostMapping
    @Operation(summary = "공통코드 등록")
    public ResponseEntity<String> InsCommonCategory(HttpServletResponse response,
                                                    @AuthenticationPrincipal UserDetails userDetails,
                                                    @RequestBody InsCommonCategoryReq req){
        try {
            req.setUserId(Integer.parseInt(userDetails.getUsername()));
            commonCategoryService.InsCommonCategory(req);
            return ResponseEntity.ok("등록 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @PutMapping
    @Operation(summary = "공통코드 수정")
    public ResponseEntity<String> UpdCommonCategory(HttpServletResponse response,
                                                    @AuthenticationPrincipal UserDetails userDetails,
                                                    @RequestBody UpdCommCategoryReq req){
        try {
            Integer userId = Integer.parseInt(userDetails.getUsername());
            commonCategoryService.UpdCommonCategory(req);
            return ResponseEntity.ok("수정 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @GetMapping
    @Operation(summary = "공통코드 조회")
    public ResponseEntity<?> SelCommonCategory(){
        try {
            return ResponseEntity.ok(commonCategoryService.SelCommonCategory());
        } catch (AccessDeniedException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @PutMapping("/isUsed")
    @Operation(summary = "공통코드 사용여부 변경")
    public ResponseEntity<String> UpdIsUsed(@RequestParam("id") int id, @RequestParam("isUsed") int isUsed){
        try {
            commonCategoryService.UpdIsUsed(id, isUsed);
            return ResponseEntity.ok("수정 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
    @PutMapping("/{id}")
    @Operation(summary = "공통코드 삭제")
    public ResponseEntity<String> DelCommonCategory(@PathVariable("id") int id){
        try {
            commonCategoryService.DelCommonCategory(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }
}
