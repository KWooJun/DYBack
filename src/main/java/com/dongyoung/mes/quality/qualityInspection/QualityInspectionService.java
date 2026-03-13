package com.dongyoung.mes.quality.qualityInspection;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.production.repository.ProductionPlanDetailRepository;
import com.dongyoung.mes.production.entity.ProductionPlanDetailEntity;
import com.dongyoung.mes.quality.QualityMapper;
import com.dongyoung.mes.quality.entity.QualityTestEntity;
import com.dongyoung.mes.quality.qualityInspection.dto.ProductRes;
import com.dongyoung.mes.quality.qualityInspection.dto.QIReq;
import com.dongyoung.mes.quality.qualityInspection.dto.QIRes;
import com.dongyoung.mes.quality.repository.QualityTestRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QualityInspectionService {
    private final QualityTestRepository qualityTestRepository;
    private final ProductionPlanDetailRepository productionPlanDetailRepository;
    private final QualityMapper qualityMapper;
    private final AuthorizationChecker authorizationChecker;

    // 분석번호 만들기
    private String generateTestSerialNumber() {
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyMMdd"));
        String prefix = "AN" + datePart + "-";

        String lastSerial = qualityTestRepository.findTopByTestSerialNumberStartingWithOrderByTestSerialNumberDesc(prefix)
                .map(QualityTestEntity::getTestSerialNumber)
                .orElse(null);

        int nextSeq = 1;
        if (lastSerial != null) {
            String seqStr = lastSerial.substring(lastSerial.lastIndexOf("-") + 1);
            nextSeq = Integer.parseInt(seqStr) + 1;
        }

        return prefix + String.format("%02d", nextSeq);
    }

    // 등록 & 수정
    @Transactional
    public void upsert(HttpServletResponse response, QIReq req) throws Exception {
        if(req.getWorkSerialNumber() == null || req.getWorkSerialNumber().isEmpty()) {
            throw new BadRequestException("작업번호를 확인해주세요.");
        }

        if(req.getId() == null || req.getId() == 0) {

            boolean isRole = authorizationChecker.hasPermission(14, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("품질검사 정보를 등록할 권한이 없습니다.");
            }

            QualityTestEntity entity = new QualityTestEntity();

            ProductionPlanDetailEntity production = productionPlanDetailRepository.findByWorkSerialNumber(req.getWorkSerialNumber());
            entity.setAnalysisDate(LocalDate.parse(req.getAnalysisDate()));
            entity.setProductionPlanDetailId(production.getId());
            entity.setInspectionTemperature(req.getInspectionTemperature());
            entity.setInspectionPressure(req.getInspectionPressure());
            entity.setInspectionWeight(req.getInspectionWeight());
            entity.setInspectionVisual(req.getInspectionVisual());
            entity.setAnalysisResults(req.getAnalysisResults());
            entity.setAnalysisNote(req.getAnalysisNote());
            entity.setUserName(req.getUserName());
            entity.setTestSerialNumber(generateTestSerialNumber());

            qualityTestRepository.saveAndFlush(entity);
        } else {

            boolean isRole = authorizationChecker.hasPermission(14, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("품질검사 정보를 수정할 권한이 없습니다.");
            }

            QualityTestEntity entity = qualityTestRepository.findById(req.getId()).orElseThrow();

            ProductionPlanDetailEntity production = productionPlanDetailRepository.findByWorkSerialNumber(req.getWorkSerialNumber());
            entity.setAnalysisDate(LocalDate.parse(req.getAnalysisDate()));
            entity.setProductionPlanDetailId(production.getId());
            entity.setInspectionTemperature(req.getInspectionTemperature());
            entity.setInspectionPressure(req.getInspectionPressure());
            entity.setInspectionWeight(req.getInspectionWeight());
            entity.setInspectionVisual(req.getInspectionVisual());
            entity.setAnalysisResults(req.getAnalysisResults());
            entity.setAnalysisNote(req.getAnalysisNote());
            entity.setUserName(req.getUserName());

            qualityTestRepository.saveAndFlush(entity);
        }
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(14, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("품질검사 정보를 삭제할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        qualityTestRepository.deleteById(id);
    }


    // 조회
    @Transactional
    public List<QIRes> getQualityInspectionList() {

        boolean isRole = authorizationChecker.hasPermission(14, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("품질검사 정보를 조회할 권한이 없습니다.");
        }

        List<QIRes> list = qualityMapper.getQualityInspectionList();

        for(QIRes res : list) {
            res.setSpec(res.getWidth() + " * " + res.getDepth() + " * " + res.getHeight());
        }

        return qualityMapper.getQualityInspectionList();
    }

    // 생산정보 가져오기
    @Transactional
    public List<ProductRes> getProductList() {

        boolean isRole = authorizationChecker.hasPermission(14, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("품질검사 정보를 조회할 권한이 없습니다.");
        }

        List<ProductRes> list = qualityMapper.getProductInfo();

        for(ProductRes res : list) {
            res.setSpec(res.getWidth() + " * " + res.getDepth() + " * " + res.getHeight());
        }

        return qualityMapper.getProductInfo();
    }
}
