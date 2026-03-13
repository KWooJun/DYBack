package com.dongyoung.mes.production.productionAnalysis;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.production.entity.ProductionResultNoteEntity;
import com.dongyoung.mes.production.productionAnalysis.dto.NoteReq;
import com.dongyoung.mes.production.productionAnalysis.dto.ProductionAnalysisDetailReq;
import com.dongyoung.mes.production.productionAnalysis.dto.ProductionAnalysisDetailRes;
import com.dongyoung.mes.production.productionAnalysis.dto.ProductionAnalysisRes;
import com.dongyoung.mes.production.repository.ProductionResultNoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductionAnalysisService {
    private final ProductionAnalysisMapper productionAnalysisMapper;
    private final ProductionResultNoteRepository productionResultNoteRepository;
    private final AuthorizationChecker authorizationChecker;

    @Transactional
    public List<ProductionAnalysisRes> getProductionAnalysisList(){
        boolean isRole = authorizationChecker.hasPermission(8, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("생산성과를 조회할 권한이 없습니다.");
        }
        List<ProductionAnalysisRes> list = productionAnalysisMapper.SelProductionAnalysis();
        for(ProductionAnalysisRes res : list){
            res.setDefYearMonth(res.getDefYear() + "-" + res.getDefMonth());
        }
        return list;
    }

    @Transactional
    public List<ProductionAnalysisDetailRes> getDailyProductionPlan(Integer id){
        boolean isRole = authorizationChecker.hasPermission(8, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("생산성과를 조회할 권한이 없습니다.");
        }
        return productionAnalysisMapper.getDailyProductionPlan(id);
    }

    @Transactional
    public void upsertNote(NoteReq req){
        if(req.getNoteId() == null || req.getNoteId() == 0) {
            boolean isRole = authorizationChecker.hasPermission(8, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("생산성과를 등록할 권한이 없습니다.");
            }
            ProductionResultNoteEntity entity = new ProductionResultNoteEntity();
            entity.setNote(req.getNote());
            entity.setProductionPlanDetailId(req.getId());

            productionResultNoteRepository.saveAndFlush(entity);
        } else {
            boolean isRole = authorizationChecker.hasPermission(8, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("생산성과를 수정할 권한이 없습니다.");
            }
            ProductionResultNoteEntity entity = productionResultNoteRepository.findById(req.getNoteId()).orElseThrow();
            entity.setNote(req.getNote());

            productionResultNoteRepository.saveAndFlush(entity);
        }
    }

    @Transactional
    public void deleteNote(Integer id){
        boolean isRole = authorizationChecker.hasPermission(8, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("생산성과를 삭제할 권한이 없습니다.");
        }
        productionResultNoteRepository.deleteById(id);
    }
}
