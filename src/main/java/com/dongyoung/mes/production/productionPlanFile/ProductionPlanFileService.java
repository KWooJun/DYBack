package com.dongyoung.mes.production.productionPlanFile;


import com.dongyoung.mes.file.SimpleGcsFileService;
import com.dongyoung.mes.production.entity.ProductionPlanFileEntity;
import com.dongyoung.mes.production.productionPlanFile.dto.ProductionPlanFileDTO;
import com.dongyoung.mes.production.repository.ProductionPlanFileRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductionPlanFileService {
    private final SimpleGcsFileService simpleGcsFileService;
    private static final String GCS_PREFIX = "productionPlan/";
    private final ProductionPlanFileRepository productionPlanFileRepository;

    private String convertFileSize(long size){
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
    public ProductionPlanFileDTO uploadFile(MultipartFile file) throws IOException {
        String gcsPath = simpleGcsFileService.uploadFile(file, GCS_PREFIX);

        String readableSize = convertFileSize(file.getSize());

        ProductionPlanFileEntity entity = new ProductionPlanFileEntity();
        entity.setFileName(file.getOriginalFilename());
        entity.setFileAddress(gcsPath);
        entity.setFileSize(gcsPath);
        entity.setProductionPlanId(null);
        entity.setCreatedAt(LocalDateTime.now());

        productionPlanFileRepository.saveAndFlush(entity);

        ProductionPlanFileDTO dto = new ProductionPlanFileDTO();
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
        ProductionPlanFileEntity entity = productionPlanFileRepository.findById(id).orElseThrow();
        simpleGcsFileService.deleteFile(entity.getFileAddress());
        productionPlanFileRepository.deleteById(id);
    }
    // 파일 다운로드
    @Transactional
    public byte[] downloadFile(Integer id) {
        ProductionPlanFileEntity entity = productionPlanFileRepository.findById(id).orElseThrow();
        return simpleGcsFileService.downloadFile(entity.getFileAddress());
    }
    // 파일 메타 조회
    @Transactional
    public ProductionPlanFileEntity getFileInfo(Integer id) {
        return productionPlanFileRepository.findById(id).orElseThrow();
    }
}
