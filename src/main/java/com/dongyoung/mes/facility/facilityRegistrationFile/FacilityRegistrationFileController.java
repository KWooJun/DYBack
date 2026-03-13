package com.dongyoung.mes.facility.facilityRegistrationFile;

import com.dongyoung.mes.facility.entity.MachineFileEntity;
import com.dongyoung.mes.facility.facilityRegistrationFile.dto.FacilityRegistrationFileDTO;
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
@RequestMapping("/facilityRegistrationFile")
@Tag(name = "설비 등록 파일")
public class FacilityRegistrationFileController {

    private final FacilityRegistrationFileService facilityRegistrationFileService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "파일 등록")
    public ResponseEntity<?> uploadFile(
            @Parameter(description = "업로드할 파일", required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE, schema = @Schema(type = "string", format = "binary"))) @RequestParam("file") MultipartFile file)
            throws IOException {
        try {
            FacilityRegistrationFileDTO dto = facilityRegistrationFileService.uploadFile(file);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "파일 삭제")
    public ResponseEntity<String> deleteFile(@PathVariable("id") Integer id) {
        try {
            facilityRegistrationFileService.deleteFile(id);
            return ResponseEntity.ok("파일 삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable("id") Integer id) {
        MachineFileEntity fileEntity = facilityRegistrationFileService.getFileInfo(id);
        byte[] data = facilityRegistrationFileService.downloadFile(id);

        String fileName = fileEntity.getFileName();
        String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + encodedFileName + "\"; filename*=UTF-8''" + encodedFileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)  // 강제 지정
                .body(data);
    }
}
