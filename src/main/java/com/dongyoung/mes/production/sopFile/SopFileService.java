package com.dongyoung.mes.production.sopFile;

import com.dongyoung.mes.file.SimpleGcsFileService;
import com.dongyoung.mes.production.entity.ProductionOperatingProceduresFileEntity;
import com.dongyoung.mes.production.repository.ProductionOperatingProceduresFileRepository;
import com.dongyoung.mes.production.sopFile.dto.SopFileDTO;
import com.dongyoung.mes.quality.defectiveAnalysisFile.dto.QualityAnalysisTestFileDTO;
import com.dongyoung.mes.quality.entity.QualityTestFileEntity;
import com.dongyoung.mes.quality.repository.QualityTestFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SopFileService {

    // GCP service
    private final SimpleGcsFileService simpleGcsFileService;

    // GCP 폴더 경로
    private static final String GCS_PREFIX = "production/productionOperatingProcedures/";

    private final ProductionOperatingProceduresFileRepository productionOperatingProceduresFileRepository;

    // 파일 크기 변호나
    private String convertFileSize(long size) {
        String[] units = {"KB", "MB", "GB"};
        double displaySize = size / 1024.0; // 최소 KB
        int unitIndex = 0;

        while (displaySize >= 1024 && unitIndex < units.length - 1) {
            displaySize /= 1024;
            unitIndex++;
        }

        return String.format("%.2f %s", displaySize, units[unitIndex]);
    }

    // 파일 업로드
    @Transactional
    public SopFileDTO uploadFile(MultipartFile file) throws IOException {
        String gcsPath = simpleGcsFileService.uploadFile(file, GCS_PREFIX);

        String readableSize = convertFileSize(file.getSize());

        ProductionOperatingProceduresFileEntity entity = new ProductionOperatingProceduresFileEntity();
        entity.setFileName(file.getOriginalFilename());
        entity.setFileAddress(gcsPath);
        entity.setFileSize(readableSize);
        entity.setProceduresId(null);
        entity.setCreatedAt(LocalDateTime.now());

        productionOperatingProceduresFileRepository.saveAndFlush(entity);

        SopFileDTO dto = new SopFileDTO();
        dto.setId(entity.getId());
        dto.setFileName(entity.getFileName());
        dto.setFileAddress(entity.getFileAddress());
        dto.setFileSize(entity.getFileSize());
        dto.setCreatedAt(String.valueOf(entity.getCreatedAt()));

        return dto;
    }

    // 파일 삭제
    @Transactional
    public void deleteFile(Integer id) {
        ProductionOperatingProceduresFileEntity entity = productionOperatingProceduresFileRepository.findById(id).orElseThrow();
        simpleGcsFileService.deleteFile(entity.getFileAddress());
        productionOperatingProceduresFileRepository.deleteById(id);
    }

    // 파일 다운로드
    @Transactional
    public byte[] downloadFile(Integer id) {
        ProductionOperatingProceduresFileEntity entity = productionOperatingProceduresFileRepository.findById(id).orElseThrow();
        return simpleGcsFileService.downloadFile(entity.getFileAddress());
    }

    // 파일 메타 조회
    @Transactional
    public ProductionOperatingProceduresFileEntity getFileInfo(Integer id) {
        return productionOperatingProceduresFileRepository.findById(id).orElseThrow();
    }
}
