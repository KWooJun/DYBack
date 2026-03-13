package com.dongyoung.mes.production.productionPlanDetailFile;


import com.dongyoung.mes.production.entity.ProductionPlanDetailFile;
import com.dongyoung.mes.production.productionPlanDetailFile.dto.ProductionPlanDetailFileDTO;
import com.dongyoung.mes.util.MimeTypeUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequiredArgsConstructor
@RequestMapping("/productionPlanDetailFile")
@Tag(name = "생산계획 상세 파일")
public class ProductionPlanDetailFileController {
    private final ProductionPlanDetailFileService productionPlanDetailFileService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "파일 등록")
    public ResponseEntity<?> uploadFile(
            @Parameter(description = "업로드할 파일", required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE, schema = @Schema(type = "string", format = "binary"))) @RequestParam("file") MultipartFile file)
            throws IOException {
        try {
            ProductionPlanDetailFileDTO dto = productionPlanDetailFileService.uploadFile(file);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "파일 삭제")
    public ResponseEntity<?> deleteFile(@PathVariable("id") Integer id) {
        try {
            productionPlanDetailFileService.deleteFile(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/download/{id}")
    @Operation(summary = "파일 다운로드")
    public ResponseEntity<byte[]> downloadFile(@PathVariable("id") Integer id) {
        ProductionPlanDetailFile fileEntity = productionPlanDetailFileService.getFileInfo(id);
        byte[] data = productionPlanDetailFileService.downloadFile(id);

        String fileName = fileEntity.getFileName();
        String contentType = MimeTypeUtil.detectMimeType(fileName);

        String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + encodedFileName + "\"; filename*=UTF-8''" + encodedFileName)
                .header(HttpHeaders.CONTENT_TYPE, contentType)
                .body(data);

    }

}
