package com.dongyoung.mes.quality.defectiveAnalysisFile;

import com.dongyoung.mes.facility.entity.MachineFileEntity;
import com.dongyoung.mes.facility.facilityRegistrationFile.dto.FacilityRegistrationFileDTO;
import com.dongyoung.mes.quality.defectiveAnalysisFile.dto.QualityAnalysisTestFileDTO;
import com.dongyoung.mes.quality.entity.QualityTestFileEntity;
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
@RequestMapping("/defectiveAnalysisFile")
@Tag(name = "불량분석 파일")
public class DefectiveAnalysisFileController {
    private final DefectiveAnalysisFileService defectiveAnalysisFileService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "파일 등록")
    public ResponseEntity<?> uploadFile(
            @Parameter(description = "업로드할 파일", required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE, schema = @Schema(type = "string", format = "binary"))) @RequestParam("file") MultipartFile file)
            throws IOException {
        try {
            QualityAnalysisTestFileDTO dto = defectiveAnalysisFileService.uploadFile(file);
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
            defectiveAnalysisFileService.deleteFile(id);
            return ResponseEntity.ok("파일 삭제 완료");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류 발생");
        }
    }

    @GetMapping("/download/{id}")
    @Operation(summary = "파일 다운로드")
    public ResponseEntity<byte[]> downloadFile(@PathVariable("id") Integer id) {
        QualityTestFileEntity fileEntity = defectiveAnalysisFileService.getFileInfo(id);
        byte[] data = defectiveAnalysisFileService.downloadFile(id);

        String fileName = fileEntity.getFileName();

        String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + encodedFileName + "\"; filename*=UTF-8''" + encodedFileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(data);
    }
}
