package com.dongyoung.mes.system.group_role;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.system.entity.GroupEntity;
import com.dongyoung.mes.system.entity.ModuleEntity;
import com.dongyoung.mes.system.entity.ModuleGroupRoleEntity;
import com.dongyoung.mes.system.group.GroupRoleDTO;
import com.dongyoung.mes.system.repository.GroupRepository;
import com.dongyoung.mes.system.repository.ModuleGroupRoleRepository;
import com.dongyoung.mes.system.repository.ModuleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class GroupRoleService {

    private final GroupRepository groupRepository;
    private final ModuleGroupRoleRepository moduleGroupRoleRepository;
    private final ModuleRepository moduleRepository;

    private final ModelMapper modelMapper;
    private final AuthorizationChecker authorizationChecker;

    /**
     * 📌 그룹 권한 조회
     */
    @Transactional(readOnly = true)
    public List<GroupRoleDTO.ResponseDTO> getAllGroupRole(Integer groupId) {

        boolean isRole = authorizationChecker.hasPermission(31, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("정보를 조회할 권한이 없습니다.");
        }

        groupRepository.findById(groupId).orElseThrow(() -> new NoSuchElementException("해당 그룹이 존재하지 않습니다."));

        List<ModuleGroupRoleEntity> entities = moduleGroupRoleRepository.findWithGroupAndModuleByGroupId(groupId);

        return entities.stream()
                .map(entity -> {
                    return modelMapper.map(entity, GroupRoleDTO.ResponseDTO.class);
                })
                .collect(Collectors.toList());
    }

    /**
     * 📌 등록/수정
     */
    @Transactional
    public void upsertUser(List<GroupRoleDTO.RequestDTO> requests) {
        for (GroupRoleDTO.RequestDTO request : requests) {

            Optional<ModuleGroupRoleEntity> optional = moduleGroupRoleRepository.findByGroup_IdAndModule_Id(
                    request.getGroupId(),
                    request.getModuleId()
            );

            if (optional.isPresent()) {
                // 수정
                boolean isRole = authorizationChecker.hasPermission(31, AuthorizationChecker.RoleType.UPDATE);
                if (!isRole) {
                    throw new AccessDeniedException("정보를 수정할 권한이 없습니다.");
                }

                ModuleGroupRoleEntity entity = optional.get();

                entity.setReadRole(request.getReadRole());
                entity.setCreateRole(request.getCreateRole());
                entity.setDeleteRole(request.getDeleteRole());
                entity.setUpdateRole(request.getUpdateRole());

                moduleGroupRoleRepository.save(entity);

            } else {
                // 등록
                boolean isRole = authorizationChecker.hasPermission(31, AuthorizationChecker.RoleType.CREATE);
                if (!isRole) {
                    throw new AccessDeniedException("정보를 등록할 권한이 없습니다.");
                }

                GroupEntity group = groupRepository.findById(request.getGroupId())
                        .orElseThrow(() -> new NoSuchElementException("그룹이 존재하지 않습니다."));

                ModuleEntity module = moduleRepository.findById(request.getModuleId())
                        .orElseThrow(() -> new NoSuchElementException("모듈이 존재하지 않습니다."));

                ModuleGroupRoleEntity entity = ModuleGroupRoleEntity.builder()
                        .group(group)
                        .module(module)
                        .readRole(request.getReadRole())
                        .createRole(request.getCreateRole())
                        .updateRole(request.getUpdateRole())
                        .deleteRole(request.getDeleteRole())
                        .build();

                moduleGroupRoleRepository.save(entity);
            }
        }
    }


}
