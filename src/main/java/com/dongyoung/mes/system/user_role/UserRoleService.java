package com.dongyoung.mes.system.user_role;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.system.entity.ModuleEntity;
import com.dongyoung.mes.system.entity.ModuleGroupRoleEntity;
import com.dongyoung.mes.system.entity.ModulePersonalRoleEntity;
import com.dongyoung.mes.system.repository.ModuleGroupRoleRepository;
import com.dongyoung.mes.system.repository.ModulePersonalRoleRepository;
import com.dongyoung.mes.system.repository.ModuleRepository;
import com.dongyoung.mes.system.repository.UserRepository;
import com.dongyoung.mes.util.SecurityUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserRoleService {

    private final UserRepository userRepository;
    private final ModulePersonalRoleRepository modulePersonalRoleRepository;
    private final ModuleGroupRoleRepository moduleGroupRoleRepository;
    private final ModuleRepository moduleRepository;

    private final AuthorizationChecker authorizationChecker;
    private final SecurityUtil securityUtil;

    /**
     * 📌 개인 권한 조회
     */
    @Transactional(readOnly = true)
    public List<UserRoleDTO.ResponseDTO> getUserPersonalRoles() {

        int userId = securityUtil.getCurrentUserId();

        // 사용자 그룹 ID 조회
        Integer groupId = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("해당 사용자가 존재하지 않습니다."))
                .getGroup().getId();

        // 그룹 권한 중 readRole = true 인 모듈만 필터링
        List<ModuleEntity> readableModules = moduleGroupRoleRepository
                .findWithGroupAndModuleByGroupId(groupId).stream()
                .filter(ModuleGroupRoleEntity::getReadRole)
                .map(ModuleGroupRoleEntity::getModule)
                .sorted(Comparator.comparing(ModuleEntity::getSortOrder))
                .toList();

        // 개인 권한 목록 (moduleId -> entity 매핑)
        Map<Integer, ModulePersonalRoleEntity> personalRoleMap = modulePersonalRoleRepository
                .findWithUserAndModuleByUserId(userId).stream()
                .collect(Collectors.toMap(
                        e -> e.getModule().getId(),
                        e -> e
                ));

        // 병합 결과 반환
        return readableModules.stream()
                .map(module -> {
                    ModulePersonalRoleEntity personal = personalRoleMap.get(module.getId());

                    return UserRoleDTO.ResponseDTO.builder()
                            .id(personal != null ? personal.getId() : null)
                            .userId(userId)
                            .moduleId(module.getId())
                            .moduleName(module.getModuleName())
                            .isHidden(personal != null ? personal.getIsHidden() : null)
                            .build();
                })
                .toList();
    }

    /**
     * 📌 등록/수정
     */
    @Transactional
    public void upsertUserPersonalRoles(HttpServletResponse response,
                                        Integer userId,
                                        List<UserRoleDTO.RequestDTO> requests) {
        requests.forEach(request -> {request.setUserId(userId);});

        for (UserRoleDTO.RequestDTO request : requests) {
            // 권한 & 본인 & 그룹 권한 체크
            checkReadAccess(request.getUserId());
            checkGroupReadable(request.getUserId(), request.getModuleId());

            Optional<ModulePersonalRoleEntity> optional = modulePersonalRoleRepository
                    .findByUser_IdAndModule_Id(request.getUserId(), request.getModuleId());

            if (optional.isPresent()) {
                // 수정
                if (!authorizationChecker.hasPermission(34, AuthorizationChecker.RoleType.UPDATE)) {
                    throw new AccessDeniedException("정보를 수정할 권한이 없습니다.");
                }
                ModulePersonalRoleEntity entity = optional.get();
                entity.setIsHidden(request.getIsHidden());
                modulePersonalRoleRepository.save(entity);
            } else {
                // 등록
                if (!authorizationChecker.hasPermission(34, AuthorizationChecker.RoleType.CREATE)) {
                    throw new AccessDeniedException("정보를 등록할 권한이 없습니다.");
                }
                ModulePersonalRoleEntity newEntity = ModulePersonalRoleEntity.builder()
                        .user(userRepository.findById(request.getUserId())
                                .orElseThrow(() -> new NoSuchElementException("존재하지 않는 사용자입니다.")))
                        .module(moduleRepository.findById(request.getModuleId())
                                .orElseThrow(() -> new NoSuchElementException("모듈이 존재하지 않습니다.")))
                        .isHidden(Boolean.TRUE.equals(request.getIsHidden()))
                        .build();
                modulePersonalRoleRepository.save(newEntity);
            }
        }
    }

    /**
     * 📌 그룹 권한에 해당 모듈의 '읽기 권한'이 있는지 확인
     */
    private void checkGroupReadable(Integer userId, Integer moduleId) {
        Integer groupId = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("존재하지 않는 사용자입니다."))
                .getGroup().getId();
        List<ModuleGroupRoleEntity> groupRoles = moduleGroupRoleRepository
                .findWithGroupAndModuleByGroupId(groupId);
        boolean ok = groupRoles.stream()
                .anyMatch(r -> r.getModule().getId().equals(moduleId) && Boolean.TRUE.equals(r.getReadRole()));

        if (!ok) {
            throw new AccessDeniedException("해당 모듈에 대한 그룹 권한이 없습니다.");
        }
    }

    /**
     * 📌 '본인 조회 권한' 체크
     */
    private void checkReadAccess(Integer userId) {
        if (!authorizationChecker.hasPermission(34, AuthorizationChecker.RoleType.READ)) {
            throw new AccessDeniedException("정보 조회 권한이 없습니다.");
        }
        int currentUserId = securityUtil.getCurrentUserId();
        if (!userId.equals(currentUserId)) {
            throw new SecurityException("본인 정보만 조회할 수 있습니다.");
        }
    }



}
