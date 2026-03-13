package com.dongyoung.mes.energy;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.energy.dto.*;
import com.dongyoung.mes.facility.entity.MachineHistoryEntity;
import com.dongyoung.mes.facility.repository.MachineHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnergyService {

    private final MachineHistoryRepository machineHistoryRepository;
    private final EnergyMapper energyMapper;
    private final AuthorizationChecker authorizationChecker;

    // 종합전력 수정
    @Transactional
    public void updateTotal(TotalReq req) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(17, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("종합전력 사용량 정보를 수정할 권한이 없습니다.");
        }

        if(req.getId() == null || req.getId() == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        MachineHistoryEntity entity = machineHistoryRepository.findById(req.getId()).orElseThrow();
        entity.setNote(req.getNote());

        machineHistoryRepository.saveAndFlush(entity);
    }

    // 종합전력 삭제
    @Transactional
    public void deleteTotal(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(17, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("종합전력 사용량 정보를 삭제할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        MachineHistoryEntity entity = machineHistoryRepository.findById(id).orElseThrow();
        entity.setNote(null);

        machineHistoryRepository.saveAndFlush(entity);
    }

    // 종합전력 조회
    @Transactional
    public List<TotalRes> getTotalList() {

        boolean isRole = authorizationChecker.hasPermission(17, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("종합전력 사용량 정보를 조회할 권한이 없습니다.");
        }

        return energyMapper.getTotalList();
    }

    // 기간별 조회
    @Transactional
    public List<PeriodRes> getPeriodList() {

        boolean isRole = authorizationChecker.hasPermission(18, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("기간별전력 사용량 정보를 조회할 권한이 없습니다.");
        }

        return energyMapper.getPeriodList();
    }

    // 설비별 조회
    @Transactional
    public List<FacilityRes> getFacilityList() {

        boolean isRole = authorizationChecker.hasPermission(19, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("설비별전력 사용량 정보를 조회할 권한이 없습니다.");
        }

        return energyMapper.getFacilityList();
    }

    // AI 기반 수정
    @Transactional
    public void updateAi(AiReq req) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(20, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("AI기반 전기에너지 사용예측/분석 정보를 수정할 권한이 없습니다.");
        }

        if(req.getId() == null || req.getId() == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        MachineHistoryEntity entity =  machineHistoryRepository.findById(req.getId()).orElseThrow();
        entity.setNote(req.getNote());

        machineHistoryRepository.saveAndFlush(entity);
    }

    // AI 기반 삭제
    @Transactional
    public void deleteAi(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(20, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("AI기반 전기에너지 사용예측/분석 정보를 삭제할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        MachineHistoryEntity entity =  machineHistoryRepository.findById(id).orElseThrow();
        entity.setNote(null);

        machineHistoryRepository.saveAndFlush(entity);
    }

    // AI 기반 조회
    @Transactional
    public List<AiRes> getAiList() {

        boolean isRole = authorizationChecker.hasPermission(20, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("AI기반 전기에너지 사용예측/분석 정보를 조회할 권한이 없습니다.");
        }

        return energyMapper.getAiList();
    }
}
