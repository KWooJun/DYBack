package com.dongyoung.mes.facility.facilityRegistrationFile;

import com.dongyoung.mes.facility.entity.MachineFileEntity;
import com.dongyoung.mes.facility.facilityRegistrationFile.dto.FacilityRegistrationFileDTO;
import com.dongyoung.mes.facility.repository.MachineFileRepository;
import com.dongyoung.mes.file.SimpleGcsFileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class FacilityRegistrationFileService {

    // GCP service
    private final SimpleGcsFileService simpleGcsFileService;

    // GCP 폴더 경로
    private static final String GCS_PREFIX = "facility/registration/";

    private final MachineFileRepository machineFileRepository;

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
    public FacilityRegistrationFileDTO uploadFile(MultipartFile file) throws IOException {
        String gcsPath = simpleGcsFileService.uploadFile(file, GCS_PREFIX);

        String readableSize = convertFileSize(file.getSize());

        MachineFileEntity entity = new MachineFileEntity();
        entity.setFileName(file.getOriginalFilename());
        entity.setFileAddress(gcsPath);
        entity.setFileSize(readableSize);
        entity.setMachineId(null);
        entity.setCreatedAt(LocalDateTime.now());

        machineFileRepository.saveAndFlush(entity);

        FacilityRegistrationFileDTO dto = new FacilityRegistrationFileDTO();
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
        MachineFileEntity entity = machineFileRepository.findById(id).orElseThrow();
        simpleGcsFileService.deleteFile(entity.getFileAddress());
        machineFileRepository.deleteById(id);
    }

    // 파일 다운로드
    @Transactional
    public byte[] downloadFile(Integer id) {
        MachineFileEntity entity = machineFileRepository.findById(id).orElseThrow();
        return simpleGcsFileService.downloadFile(entity.getFileAddress());
    }

    // 파일 메타 조회
    @Transactional
    public MachineFileEntity getFileInfo(Integer id) {
        return machineFileRepository.findById(id).orElseThrow();
    }
}
