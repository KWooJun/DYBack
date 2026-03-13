package com.dongyoung.mes.facility.inspectionManagement;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.facility.FacilityMapper;
import com.dongyoung.mes.facility.entity.MachineInspectionManagementEntity;
import com.dongyoung.mes.facility.inspectionManagement.dto.IMReq;
import com.dongyoung.mes.facility.inspectionManagement.dto.IMDetailRes;
import com.dongyoung.mes.facility.inspectionManagement.dto.IMRes;
import com.dongyoung.mes.facility.repository.MachineInspectionManagementRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InspectionManagementService {
    private final MachineInspectionManagementRepository machineInspectionManagementRepository;
    private final FacilityMapper facilityMapper;
    private final AuthorizationChecker authorizationChecker;

    // 등록 & 수정
    @Transactional
    public void upsert(HttpServletResponse response, IMReq req) {
        if(req.getId() == null) {

            boolean isRole = authorizationChecker.hasPermission(22, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("점검관리 정보를 등록할 권한이 없습니다.");
            }

            MachineInspectionManagementEntity entity = new MachineInspectionManagementEntity();
            entity.setInspectionCategory(req.getInspectionCategory());
            entity.setInspectionDetail(req.getInspectionDetail());
            entity.setInspectionResult(req.getInspectionResult());
            entity.setSpecialNote(req.getSpecialNote());
            entity.setCreatedAt(LocalDateTime.now());
            entity.setInspectionAt(LocalDate.parse(req.getInspectionAt()));
            entity.setMachineId(req.getMachineId());
            entity.setUserName(req.getUserName());

            machineInspectionManagementRepository.saveAndFlush(entity);
        } else {

            boolean isRole = authorizationChecker.hasPermission(22, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("점검관리 정보를 수정할 권한이 없습니다.");
            }

            MachineInspectionManagementEntity entity = machineInspectionManagementRepository.findById(req.getId()).orElseThrow();
            entity.setInspectionCategory(req.getInspectionCategory());
            entity.setInspectionDetail(req.getInspectionDetail());
            entity.setInspectionResult(req.getInspectionResult());
            entity.setSpecialNote(req.getSpecialNote());
            entity.setInspectionAt(LocalDate.parse(req.getInspectionAt()));
            entity.setUserName(req.getUserName());

            machineInspectionManagementRepository.saveAndFlush(entity);
        }
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(22, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("점검관리 정보를 삭제할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        machineInspectionManagementRepository.deleteById(id);
    }

    // 설비 조회
    @Transactional
    public List<IMRes> getMachineList() {

        boolean isRole = authorizationChecker.hasPermission(22, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("점검관리 정보를 조회할 권한이 없습니다.");
        }

        return facilityMapper.getMachineList();
    }


    // 상세 조회
    @Transactional
    public List<IMDetailRes> getInspectionList(Integer machineId) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(22, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("점검관리 정보를 조회할 권한이 없습니다.");
        }

        if(machineId == null || machineId == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        return facilityMapper.getInspectionList(machineId);
    }
}
