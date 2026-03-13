package com.dongyoung.mes.quality.defectiveAnalysis;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.quality.QualityMapper;
import com.dongyoung.mes.quality.defectiveAnalysis.dto.DefectiveReq;
import com.dongyoung.mes.quality.defectiveAnalysis.dto.DefectiveRes;
import com.dongyoung.mes.quality.defectiveAnalysisFile.DefectiveAnalysisFileService;
import com.dongyoung.mes.quality.entity.QualityTestEntity;
import com.dongyoung.mes.quality.entity.QualityTestFileEntity;
import com.dongyoung.mes.quality.repository.QualityTestFileRepository;
import com.dongyoung.mes.quality.repository.QualityTestRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DefectiveService {
    private final QualityTestRepository qualityTestRepository;
    private final QualityTestFileRepository qualityTestFileRepository;
    private final DefectiveAnalysisFileService defectiveAnalysisFileService;
    private final QualityMapper qualityMapper;
    private final AuthorizationChecker authorizationChecker;

    // 수정
    @Transactional
    public void update(DefectiveReq req) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(16, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("불량분석 정보를 수정할 권한이 없습니다.");
        }
        
        if (req.getId() == null || req.getId() == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        QualityTestEntity entity = qualityTestRepository.findById(req.getId()).orElseThrow();
        entity.setDefectType(req.getDefectType());
        entity.setDefectReason(req.getDefectReason());
        entity.setAnalysisNote(req.getAnalysisNote());
        entity.setUserName(req.getUserName());

        qualityTestRepository.saveAndFlush(entity);

        // 기존 파일 중 keepFileIds에 없는 것 삭제
        List<Integer> keepFileIds = req.getKeepFileIds() != null ? req.getKeepFileIds() : List.of();
        List<QualityTestFileEntity> existingFiles = qualityTestFileRepository.findByQualityTestId(entity.getId());

        for (QualityTestFileEntity existingFile : existingFiles) {
            if (!keepFileIds.contains(existingFile.getId())) {
                defectiveAnalysisFileService.deleteFile(existingFile.getId());
            }
        }

        // 새 파일 연결
        if (req.getFileIds() != null) {
            for (Integer fileId : req.getFileIds()) {
                QualityTestFileEntity fileEntity = qualityTestFileRepository.findById(fileId).orElseThrow();
                fileEntity.setQualityTestId(entity.getId());
                qualityTestFileRepository.saveAndFlush(fileEntity);
            }
        }
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(16, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("불량분석 정보를 삭제할 권한이 없습니다.");
        }
        
        if (id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        QualityTestEntity entity = qualityTestRepository.findById(id).orElseThrow();
        entity.setDefectType(null);
        entity.setDefectReason(null);
        entity.setAnalysisNote(null);

        qualityTestRepository.saveAndFlush(entity);

        List<QualityTestFileEntity> qualityTestFile = qualityTestFileRepository.findByQualityTestId(entity.getId());

        for (QualityTestFileEntity file : qualityTestFile) {
            defectiveAnalysisFileService.deleteFile(file.getId());
        }
    }

    // 조회
    @Transactional
    public List<DefectiveRes> getDefectiveList() {

        boolean isRole = authorizationChecker.hasPermission(16, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("불량분석 정보를 조회할 권한이 없습니다.");
        }
        
        List<DefectiveRes> list = qualityMapper.getDefectiveList();
        for (DefectiveRes res : list) {

            res.setSpec(res.getWidth() + " * " + res.getDepth() + " * " + res.getHeight());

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