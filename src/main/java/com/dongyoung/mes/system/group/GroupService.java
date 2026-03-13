package com.dongyoung.mes.system.group;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.system.entity.GroupEntity;
import com.dongyoung.mes.system.entity.ModuleEntity;
import com.dongyoung.mes.system.entity.ModuleGroupRoleEntity;
import com.dongyoung.mes.system.repository.GroupRepository;
import com.dongyoung.mes.system.repository.ModuleGroupRoleRepository;
import com.dongyoung.mes.system.repository.ModuleRepository;
import com.dongyoung.mes.system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final ModelMapper modelMapper;
    private final AuthorizationChecker authorizationChecker;
    private final ModuleGroupRoleRepository moduleGroupRoleRepository;
    private final ModuleRepository moduleRepository;
    private final UserRepository userRepository;

    /**
     * 📌 전체 조회
     */
    @Transactional(readOnly = true)
    public List<GroupDTO> getAllGroup() {

        boolean isRole = authorizationChecker.hasPermission(31, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("그룹 정보를 조회할 권한이 없습니다.");
        }

        List<GroupEntity> entities = groupRepository.findAll();

        return entities.stream()
                .map(entity -> modelMapper.map(entity, GroupDTO.class))
                .collect(Collectors.toList());
    }

    /**
     * 📌 등록/수정
     */
    @Transactional
    public void upsertGroup(GroupDTO request) {
        if (request.getId() != null) {

            boolean isRole = authorizationChecker.hasPermission(31, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("그룹 정보를 수정할 권한이 없습니다.");
            }

            Optional<GroupEntity> optionalGroup = groupRepository.findById(request.getId());

            if (optionalGroup.isPresent()) {
                GroupEntity entity = optionalGroup.get();

                if (groupRepository.existsByGroupNameAndIdNot(request.getGroupName(), request.getId())) {
                    throw new DuplicateKeyException("이미 사용중인 그룹명 입니다.");
                }

                entity.setGroupName(request.getGroupName());
                entity.setIsUsed(request.getIsUsed());

                groupRepository.save(entity);
                return;
            }
        }

        boolean isRole = authorizationChecker.hasPermission(31, AuthorizationChecker.RoleType.CREATE);
        if (!isRole) {
            throw new AccessDeniedException("그룹 정보를 등록할 권한이 없습니다.");
        }

        if (groupRepository.existsByGroupName(request.getGroupName())) {
            throw new DuplicateKeyException("이미 사용중인 그룹명 입니다.");
        }

        GroupEntity groupEntity = new GroupEntity();
        groupEntity.setGroupName(request.getGroupName());
        groupEntity.setIsUsed(request.getIsUsed());

        groupRepository.save(groupEntity);

        for(int i=1; i<=37; i++) {
            ModuleGroupRoleEntity groupRole = new ModuleGroupRoleEntity();
            ModuleEntity module = moduleRepository.findById(i).orElseThrow();
            groupRole.setGroup(groupEntity);
            groupRole.setModule(module);
            groupRole.setCreateRole(true);
            groupRole.setReadRole(true);
            groupRole.setUpdateRole(true);
            groupRole.setDeleteRole(true);
            moduleGroupRoleRepository.save(groupRole);
        }


    }

    /**
     * 📌 삭제
     */
    @Transactional
    public void deleteGroup(int id) {
        boolean isRole = authorizationChecker.hasPermission(31, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("그룹 정보를 삭제할 권한이 없습니다.");
        }

        GroupEntity group = groupRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 데이터가 존재하지 않습니다."));

        // 해당 그룹에 속한 사용자가 있는지 검사
        long userCount = userRepository.countByGroup_Id(group.getId());
        if (userCount > 0) {
            throw new IllegalStateException(userCount + "명의 사용자가 해당 그룹에 포함되어 있어 삭제할 수 없습니다.");
        }

        // 그룹 삭제 진행
        groupRepository.delete(group);
    }


}
