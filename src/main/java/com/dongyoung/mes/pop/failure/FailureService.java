package com.dongyoung.mes.pop.failure;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.facility.entity.MachineFailureHistoryEntity;
import com.dongyoung.mes.facility.repository.MachineFailureHistoryRepository;
import com.dongyoung.mes.pop.PopMapper;
import com.dongyoung.mes.pop.failure.dto.FailureReq;
import com.dongyoung.mes.pop.failure.dto.FailureRes;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FailureService {
    private final MachineFailureHistoryRepository machineFailureHistoryRepository;
    private final PopMapper popMapper;
    private final AuthorizationChecker authorizationChecker;

    // 등록 & 수정
    @Transactional
    public void upsert(HttpServletResponse response, FailureReq req) {
        if (req.getId() == null || req.getId() == 0) {

            boolean isRole = authorizationChecker.hasPermission(29, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("불량/비가동 정보를 등록할 권한이 없습니다.");
            }

            MachineFailureHistoryEntity entity = new MachineFailureHistoryEntity();
            entity.setMachineId(req.getMachineId());
            entity.setFailureCategory("비가동");
            entity.setFailureDetail(req.getFailureDetail());
            entity.setFailureSolution(req.getFailureSolution());
            // Service에서 formatter 정의하고 파싱
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            entity.setFailureStart(LocalDateTime.parse(req.getFailureStart(), formatter));
            entity.setFailureEnd(LocalDateTime.parse(req.getFailureEnd(), formatter));

            Duration duration = Duration.between(
                    LocalDateTime.parse(req.getFailureStart(), formatter),
                    LocalDateTime.parse(req.getFailureEnd(), formatter)
            );
            entity.setInactivityTime(String.format("%02d:%02d", duration.toHours(), duration.toMinutesPart()));

            entity.setUserName(req.getUserName());
            entity.setCreatedAt(LocalDateTime.now());
            entity.setNote(req.getNote());

            machineFailureHistoryRepository.saveAndFlush(entity);
        } else {

            boolean isRole = authorizationChecker.hasPermission(29, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("불량/비가동 정보를 수정할 권한이 없습니다.");
            }

            MachineFailureHistoryEntity entity = machineFailureHistoryRepository.findById(req.getId()).orElseThrow();
            entity.setMachineId(req.getMachineId());
            entity.setFailureDetail(req.getFailureDetail());
            entity.setFailureSolution(req.getFailureSolution());
            // Service에서 formatter 정의하고 파싱
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            entity.setFailureStart(LocalDateTime.parse(req.getFailureStart(), formatter));
            entity.setFailureEnd(LocalDateTime.parse(req.getFailureEnd(), formatter));

            Duration duration = Duration.between(
                    LocalDateTime.parse(req.getFailureStart(), formatter),
                    LocalDateTime.parse(req.getFailureEnd(), formatter)
            );
            entity.setInactivityTime(String.format("%02d:%02d", duration.toHours(), duration.toMinutesPart()));

            entity.setUserName(req.getUserName());
            entity.setNote(req.getNote());

            machineFailureHistoryRepository.saveAndFlush(entity);
        }
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(29, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("불량/비가동 정보를 삭제할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        machineFailureHistoryRepository.deleteById(id);
    }

    // 조회
    @Transactional
    public List<FailureRes> getFailureList() {

        boolean isRole = authorizationChecker.hasPermission(29, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("불량/비가동 정보를 조회할 권한이 없습니다.");
        }

        return popMapper.getFailureList();
    }
}
