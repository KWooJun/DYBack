package com.dongyoung.mes.production.productionPlanDetailFile;


import com.dongyoung.mes.file.SimpleGcsFileService;
import com.dongyoung.mes.production.entity.ProductionPlanDetailFile;
import com.dongyoung.mes.production.productionPlanDetailFile.dto.ProductionPlanDetailFileDTO;
import com.dongyoung.mes.production.repository.ProductionPlanDetailFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductionPlanDetailFileService {
    private final SimpleGcsFileService simpleGcsFileService;
    private static final String GCS_PREFIX = "productionPlanDetail/";
    private final ProductionPlanDetailFileRepository productionPlanDetailFileRepository;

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
    public ProductionPlanDetailFileDTO uploadFile(MultipartFile file) throws Exception {
        String gcsPath = simpleGcsFileService.uploadFile(file, GCS_PREFIX);

        String readableSize = convertFileSize(file.getSize());

        ProductionPlanDetailFile entity = new ProductionPlanDetailFile();
        entity.setFileName(file.getOriginalFilename());
        entity.setFileAddress(gcsPath);
        entity.setFileSize(gcsPath);
        entity.setProductionPlanDetailId(null);
        entity.setCreatedAt(LocalDateTime.now());

        productionPlanDetailFileRepository.saveAndFlush(entity);

        ProductionPlanDetailFileDTO dto = new ProductionPlanDetailFileDTO();
        dto.setId(entity.getId());
        dto.setFileName(entity.getFileName());
        dto.setFileAddress(entity.getFileAddress());
        dto.setFileSize(entity.getFileSize());
        dto.setCreatedAt(String.valueOf(entity.getCreatedAt()));

        return dto;
    }

    @Transactional
    public void deleteFile(Integer id) {
        ProductionPlanDetailFile entity = productionPlanDetailFileRepository.findById(id).orElseThrow();
        simpleGcsFileService.deleteFile(entity.getFileAddress());
        productionPlanDetailFileRepository.deleteById(id);
    }

    @Transactional
    public byte[] downloadFile(Integer id) {
        ProductionPlanDetailFile entity = productionPlanDetailFileRepository.findById(id).orElseThrow();
        return simpleGcsFileService.downloadFile(entity.getFileAddress());
    }

    // 파일 메타 조회
    @Transactional
    public ProductionPlanDetailFile getFileInfo(Integer id) {
        return productionPlanDetailFileRepository.findById(id).orElseThrow();
    }
}
