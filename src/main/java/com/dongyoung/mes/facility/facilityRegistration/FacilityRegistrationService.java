package com.dongyoung.mes.facility.facilityRegistration;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.facility.FacilityMapper;
import com.dongyoung.mes.facility.entity.MachineEntity;
import com.dongyoung.mes.facility.entity.MachineFileEntity;
import com.dongyoung.mes.facility.facilityRegistrationFile.FacilityRegistrationFileService;
import com.dongyoung.mes.facility.facilityRegistration.dto.RegistrationReq;
import com.dongyoung.mes.facility.facilityRegistration.dto.RegistrationRes;
import com.dongyoung.mes.facility.repository.MachineFileRepository;
import com.dongyoung.mes.facility.repository.MachineRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacilityRegistrationService {
    private final MachineRepository machineRepository;
    private final MachineFileRepository machineFileRepository;
    private final FacilityRegistrationFileService facilityRegistrationFileService;
    private final FacilityMapper facilityMapper;
    private final AuthorizationChecker authorizationChecker;

    @Transactional
    public void upsert(RegistrationReq req) {
        if (req.getId() == null) {

            boolean isRole = authorizationChecker.hasPermission(21, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("설비 정보를 등록할 권한이 없습니다.");
            }

            // ===== 등록 =====
            MachineEntity entity = new MachineEntity();
            entity.setMachineName(req.getMachineName());
            entity.setSpec(req.getSpec());
            entity.setProcessName(req.getProcessName());
            entity.setPurchaseYear(req.getPurchaseYear());
            entity.setAmount(req.getAmount());
            entity.setUnit(req.getUnit());
            entity.setInstallLocation(req.getInstallLocation());
            entity.setAsCompany(req.getAsCompany());
            entity.setNote(req.getNote());
            entity.setCreatedAt(LocalDateTime.now());

            machineRepository.saveAndFlush(entity);

            // 파일 연결
            if (req.getFileIds() != null) {
                for (Integer fileId : req.getFileIds()) {
                    MachineFileEntity fileEntity = machineFileRepository.findById(fileId).orElseThrow();
                    fileEntity.setMachineId(entity.getId());
                    machineFileRepository.saveAndFlush(fileEntity);
                }
            }

        } else {

            boolean isRole = authorizationChecker.hasPermission(21, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("설비 정보를 수정할 권한이 없습니다.");
            }

            // ===== 수정 =====
            MachineEntity entity = machineRepository.findById(req.getId()).orElseThrow();
            entity.setMachineName(req.getMachineName());
            entity.setSpec(req.getSpec());
            entity.setProcessName(req.getProcessName());
            entity.setPurchaseYear(req.getPurchaseYear());
            entity.setAmount(req.getAmount());
            entity.setUnit(req.getUnit());
            entity.setInstallLocation(req.getInstallLocation());
            entity.setAsCompany(req.getAsCompany());
            entity.setNote(req.getNote());

            machineRepository.saveAndFlush(entity);

            // 기존 파일 중 keepFileIds에 없는 것 삭제
            List<Integer> keepFileIds = req.getKeepFileIds() != null ? req.getKeepFileIds() : List.of();
            List<MachineFileEntity> existingFiles = machineFileRepository.findByMachineId(entity.getId());

            for (MachineFileEntity existingFile : existingFiles) {
                if (!keepFileIds.contains(existingFile.getId())) {
                    facilityRegistrationFileService.deleteFile(existingFile.getId());
                }
            }

            // 새 파일 연결
            if (req.getFileIds() != null) {
                for (Integer fileId : req.getFileIds()) {
                    MachineFileEntity fileEntity = machineFileRepository.findById(fileId).orElseThrow();
                    fileEntity.setMachineId(entity.getId());
                    machineFileRepository.saveAndFlush(fileEntity);
                }
            }
        }
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(21, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("설비 정보를 삭제할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        // 연결된 파일도 삭제
        List<MachineFileEntity> files = machineFileRepository.findByMachineId(id);
        for (MachineFileEntity file : files) {
            facilityRegistrationFileService.deleteFile(file.getId());
        }
        machineRepository.deleteById(id);
    }

    // 조회
    @Transactional
    public List<RegistrationRes> getFacilityList() {

        boolean isRole = authorizationChecker.hasPermission(21, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("설비 정보를 조회할 권한이 없습니다.");
        }

        List<RegistrationRes> list = facilityMapper.getFacilityList();
        for (RegistrationRes res : list) {
            String fileIds = res.getFileIds();
            if (fileIds != null && !fileIds.isBlank()) {
                List<Integer> fileIdList = Arrays.stream(fileIds.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .map(Integer::valueOf)
                        .toList();
                res.setFileId(fileIdList);
            } else {
                res.setFileId(Collections.emptyList());
            }

            String fileNames = res.getFileNames();
            if (fileNames != null && !fileNames.isBlank()) {
                List<String> fileNameList = Arrays.stream(fileNames.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .toList();
                res.setFileName(fileNameList);
            } else {
                res.setFileName(Collections.emptyList());
            }
        }
        return list;
    }
}