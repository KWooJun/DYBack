package com.dongyoung.mes.quality.qualityHistory;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.quality.QualityMapper;
import com.dongyoung.mes.quality.entity.QualityTestEntity;
import com.dongyoung.mes.quality.qualityHistory.dto.QHReq;
import com.dongyoung.mes.quality.qualityHistory.dto.QualityHistoryRes;
import com.dongyoung.mes.quality.qualityHistory.dto.QualityRes;
import com.dongyoung.mes.quality.repository.QualityTestRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QualityService {
    private final QualityTestRepository qualityTestRepository;
    private final QualityMapper qualityMapper;
    private final AuthorizationChecker authorizationChecker;

    // 수정
    @Transactional
    public void update(QHReq req) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(15, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("품질이력관리 정보를 수정할 권한이 없습니다.");
        }

        if (req.getId() == null || req.getId() == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        QualityTestEntity entity = qualityTestRepository.findById(req.getId()).orElseThrow();
        entity.setAnalysisNote(req.getAnalysisNote());

        qualityTestRepository.saveAndFlush(entity);
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(15, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("품질이력관리 정보를 삭제할 권한이 없습니다.");
        }

        if (id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        QualityTestEntity entity = qualityTestRepository.findById(id).orElseThrow();
        entity.setAnalysisNote(null);

        qualityTestRepository.saveAndFlush(entity);
    }

    // 분석목록 조회
    @Transactional
    public List<QualityRes> getQualityList() {

        boolean isRole = authorizationChecker.hasPermission(15, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("품질이력관리 정보를 조회할 권한이 없습니다.");
        }

        return qualityMapper.getQualityList();
    }

    // 품질이력 조회
    @Transactional
    public List<QualityHistoryRes> getHistoryList(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(15, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("품질이력관리 정보를 조회할 권한이 없습니다.");
        }

        if (id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        return qualityMapper.getHistoryList(id);
    }
}
