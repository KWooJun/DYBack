package com.dongyoung.mes.production.sop;

import com.dongyoung.mes.production.entity.ProductionOperatingProceduresEntity;
import com.dongyoung.mes.production.entity.ProductionOperatingProceduresFileEntity;
import com.dongyoung.mes.production.repository.ProductionOperatingProceduresFileRepository;
import com.dongyoung.mes.production.repository.ProductionOperatingProceduresRepository;
import com.dongyoung.mes.production.sop.dto.SopReq;
import com.dongyoung.mes.production.sop.dto.SopRes;
import com.dongyoung.mes.production.sopFile.SopFileService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SopService {
    private final ProductionOperatingProceduresRepository productionOperatingProceduresRepository;
    private final ProductionOperatingProceduresFileRepository productionOperatingProceduresFileRepository;
    private final SopFileService sopFileService;
    private final SopMapper sopMapper;

    // 등록 & 수정
    @Transactional
    public void upsert(SopReq req) throws Exception {
        if(req.getSopCode() == null || req.getSopCode().isBlank()){
            throw new BadRequestException("SOP 코드를 확인해주세요.");
        }

        if(req.getSopName() == null || req.getSopName().isBlank()){
            throw new BadRequestException("SOP명을 확인해주세요.");
        }
        if (req.getId() == null || req.getId() == 0) {
            ProductionOperatingProceduresEntity entity = new ProductionOperatingProceduresEntity();
            entity.setSopCode(req.getSopCode());
            entity.setSopName(req.getSopName());
            entity.setVersion(req.getVersion());
            entity.setIsUsed(req.getIsUsed());
            entity.setNote(req.getNote());

            productionOperatingProceduresRepository.saveAndFlush(entity);

            // 새 파일 연결
            if (req.getFileIds() != null) {
                for (Integer fileId : req.getFileIds()) {
                    ProductionOperatingProceduresFileEntity fileEntity =
                            productionOperatingProceduresFileRepository.findById(fileId).orElseThrow();
                    fileEntity.setProceduresId(entity.getId());
                    productionOperatingProceduresFileRepository.saveAndFlush(fileEntity);
                }
            }

        } else {
            ProductionOperatingProceduresEntity entity = productionOperatingProceduresRepository.findById(req.getId()).orElseThrow();
            entity.setSopCode(req.getSopCode());
            entity.setSopName(req.getSopName());
            entity.setVersion(req.getVersion());
            entity.setIsUsed(req.getIsUsed());
            entity.setCreatedAt(LocalDate.now());
            entity.setNote(req.getNote());

            productionOperatingProceduresRepository.saveAndFlush(entity);

            // 기존 파일 중 keepFileIds에 없는 것 삭제
            List<Integer> keepFileIds = req.getKeepFileIds() != null ? req.getKeepFileIds() : List.of();
            List<ProductionOperatingProceduresFileEntity> existingFiles =
                    productionOperatingProceduresFileRepository.findAllByProceduresId(entity.getId());

            for (ProductionOperatingProceduresFileEntity existingFile : existingFiles) {
                if (!keepFileIds.contains(existingFile.getId())) {
                    sopFileService.deleteFile(existingFile.getId());
                }
            }

            // 새 파일 연결
            if (req.getFileIds() != null) {
                for (Integer fileId : req.getFileIds()) {
                    ProductionOperatingProceduresFileEntity fileEntity =
                            productionOperatingProceduresFileRepository.findById(fileId).orElseThrow();
                    fileEntity.setProceduresId(entity.getId());
                    productionOperatingProceduresFileRepository.saveAndFlush(fileEntity);
                }
            }
        }
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {
        if(id == null || id == 0){
            throw new BadRequestException("잘못된 정보입니다.");
        }
        List<ProductionOperatingProceduresFileEntity> fileEntities =
                productionOperatingProceduresFileRepository.findAllByProceduresId(id);

        for (ProductionOperatingProceduresFileEntity fileEntity : fileEntities) {
            sopFileService.deleteFile(fileEntity.getId());
        }

        ProductionOperatingProceduresEntity entity = productionOperatingProceduresRepository.findById(id).orElseThrow();
        entity.setIsUsed(false);

        productionOperatingProceduresRepository.saveAndFlush(entity);
    }

    // 조회
    @Transactional
    public List<SopRes> getSopList() {
        List<SopRes> list = sopMapper.getSopList();
        for (SopRes res : list) {
            // fileIds 파싱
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

            // fileNames 파싱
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
