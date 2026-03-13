package com.dongyoung.mes.system.profile;

import com.dongyoung.mes.system.entity.ModuleGroupRoleEntity;
import com.dongyoung.mes.system.entity.ModulePersonalRoleEntity;
import com.dongyoung.mes.system.entity.UserEntity;
import com.dongyoung.mes.system.repository.ModuleGroupRoleRepository;
import com.dongyoung.mes.system.repository.ModulePersonalRoleRepository;
import com.dongyoung.mes.system.repository.UserRepository;
import com.dongyoung.mes.util.SecurityUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileService {

    private final StandardPBEStringEncryptor encryptor;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final SecurityUtil securityUtil;
    private final PasswordEncoder passwordEncoder;
    private final ModulePersonalRoleRepository modulePersonalRoleRepository;
    private final ModuleGroupRoleRepository moduleGroupRoleRepository;


    /**
     * 📌 개인정보 조회
     */
    @Transactional(readOnly = true)
    public ProfileDTO.ResponseDTO getProfiles() {
        int currentUserId = securityUtil.getCurrentUserId();

        UserEntity entity = userRepository.findById(currentUserId)
                .orElseThrow(() -> new EntityNotFoundException("해당 사용자를 찾을 수 없습니다."));

        ProfileDTO.ResponseDTO response = modelMapper.map(entity, ProfileDTO.ResponseDTO.class);

        // 📌 복호화 처리
        try {
            if (entity.getAddress() != null) {
                response.setAddress(encryptor.decrypt(entity.getAddress()));
            }
            if (entity.getPhone() != null) {
                response.setPhone(encryptor.decrypt(entity.getPhone()));
            }
        } catch (Exception e) {
            log.warn("개인정보 복호화 실패: {}", e.getMessage());
            response.setAddress(entity.getAddress());
            response.setPhone(entity.getPhone());
        }

        // 📌 group roles 추가
        if (entity.getGroup() != null && Boolean.TRUE.equals(entity.getGroup().getIsUsed())) {
            List<ModuleGroupRoleEntity> groupRoles = moduleGroupRoleRepository.findByGroupId(entity.getGroup().getId());
            List<ProfileDTO.ModuleRoleDTO> roles = groupRoles.stream()
                    .map(r -> ProfileDTO.ModuleRoleDTO.builder()
                            .moduleId(r.getModule().getId())
                            .read(r.getReadRole())
                            .create(r.getCreateRole())
                            .update(r.getUpdateRole())
                            .delete(r.getDeleteRole())
                            .hidden(false)
                            .build())
                    .collect(Collectors.toList());

            List<ModulePersonalRoleEntity> personalRoles = modulePersonalRoleRepository.findByUserId(entity.getId());
            for (ModulePersonalRoleEntity p : personalRoles) {
                roles.stream()
                        .filter(dto -> Objects.equals(dto.getModuleId(), p.getModule().getId()))
                        .findFirst()
                        .ifPresent(dto -> dto.setHidden(p.getIsHidden()));
            }

            response.setRoles(roles);
        }

        return response;
    }


    /**
     * 📌 수정
     */
    @Transactional
    public void updateInfo(Integer userId, ProfileDTO.RequestDTO request) {
        int currentUserId = securityUtil.getCurrentUserId();
        if (!userId.equals(currentUserId)) {
            throw new SecurityException("본인 정보만 수정할 수 있습니다.");
        }

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("해당 사용자를 찾을 수 없습니다."));

        if (request.getUserName() != null) {
            user.setUserName(request.getUserName());
        }

        if (request.getPhone() != null) {
            user.setPhone(encryptor.encrypt(request.getPhone()));
        }

        if (request.getAddress() != null) {
            user.setAddress(encryptor.encrypt(request.getAddress()));
        }

        user.setUpdatedAt(LocalDateTime.now());
    }





    /**
     * 📌 비밀번호 변경
     */
    @Transactional
    public void changePW(Integer userId, PasswordDTO request) {
        int currentUserId = securityUtil.getCurrentUserId();
        if (!userId.equals(currentUserId)) {
            throw new SecurityException("본인만 비밀번호를 변경할 수 있습니다.");
        }

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("해당 사용자를 찾을 수 없습니다."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("기존 비밀번호가 일치하지 않습니다.");
        }

        String encodedNewPassword = passwordEncoder.encode(request.getNewPassword());
        user.setPassword(encodedNewPassword);
        user.setUpdatedAt(LocalDateTime.now());
    }




}
