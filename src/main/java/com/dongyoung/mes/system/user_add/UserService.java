package com.dongyoung.mes.system.user_add;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.baseInfo.entity.InfoCommonCategoryEntity;
import com.dongyoung.mes.baseInfo.repository.InfoCommonCategoryRepository;
import com.dongyoung.mes.system.entity.*;
import com.dongyoung.mes.system.repository.*;
import com.dongyoung.mes.system.user_add.dto.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserLoginHistoryRepository userLoginHistoryRepository;
    private final UserSecurityRepository userSecurityRepository;

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;
    private final AuthorizationChecker authorizationChecker;

    private final StandardPBEStringEncryptor encryptor;
    private final InfoCommonCategoryRepository infoCommonCategoryRepository;

    private final GroupRepository groupRepository;
    private final ModuleRepository moduleRepository;
    private final ModulePersonalRoleRepository modulePersonalRoleRepository;

    // 복호화 메서드 수정
    private String decryptAddress(String encryptedAddress) {
        try {
            return encryptor.decrypt(encryptedAddress);
        } catch (Exception e) {
            // 복호화 실패 시 원본 반환
            return encryptedAddress;
        }
    }

    private String decryptPhone(String encryptedPhone) {
        try {
            return encryptor.decrypt(encryptedPhone);
        } catch (Exception e) {
            // 복호화 실패 시 원본 반환
            return encryptedPhone;
        }
    }


    /**
     * 📌 전체 조회
     */
    @Transactional(readOnly = true)
    public List<UserListDTO> getAllUser() {
        boolean isRole = authorizationChecker.hasPermission(33, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("정보를 조회할 권한이 없습니다.");
        }

        List<UserListDTO> users = userRepository.findAllVisibleUsers();

        // 복호화 처리
        users.forEach(dto -> {
            try {
                if (dto.getPhone() != null) {
                    dto.setPhone(decryptPhone(dto.getPhone()));
                }
            } catch (Exception e) {
                // 복호화 실패 시 원본(암호화값) 그대로 내려감
                log.warn("데이터 복호화 실패: {}", e.getMessage());
            }
        });

        return users;
    }

    @Transactional(readOnly = true)
    public UserInfoDTO getUserInfo(Integer userId) {
        UserInfoDTO dto = userRepository.findUserInfoById(userId)
                .orElseThrow(() -> new IllegalArgumentException("해당 사용자가 존재하지 않습니다."));

        // 복호화 처리
        try {
            if (dto.getPhone() != null) {
                dto.setPhone(decryptPhone(dto.getPhone()));
            }
        } catch (Exception e) {
            log.warn("전화번호 복호화 실패: {}", e.getMessage());
        }

        try {
            if (dto.getAddress() != null) {
                dto.setAddress(decryptAddress(dto.getAddress()));
            }
        } catch (Exception e) {
            log.warn("주소 복호화 실패: {}", e.getMessage());
        }

        return dto;
    }

    /**
     * 📌 등록/수정
     */
    @Transactional
    public void upsertUser(UserDTO request) {
        Integer id = request.getId();

        if (id != null) {
            // Update mode 수정 모드
//            boolean isRole = authorizationChecker.hasPermission(42, AuthorizationChecker.RoleType.UPDATE);
//            if (!isRole) {
//                throw new AccessDeniedException("정보를 수정할 권한이 없습니다.");
//            }

            Optional<UserEntity> optionalUser = userRepository.findById(id);
            if (optionalUser.isPresent()) {
                UserEntity userEntity = optionalUser.get();

                GroupEntity group = groupRepository.findByIdAndIsUsedTrue(request.getGroupId())
                        .orElseThrow(() -> new RuntimeException("그룹 정보가 없습니다."));

                userMapper.updateEntityFromDto(request, userEntity);
                userEntity.setUpdatedAt(LocalDateTime.now());
                userEntity.setGroup(group);
                userEntity.setHireDate(request.getHireDate());
                userEntity.setSocialSecurityNumber(request.getSocialSecurityNumber());
                userEntity.setAddress(encryptor.encrypt(request.getAddress()));
                userEntity.setPhone(encryptor.encrypt(request.getPhone()));
                userEntity.setIsUsed(request.getIsUsed());

                userRepository.save(userEntity);
                return;
            }
        }

        // Create mode
//        boolean isRole = authorizationChecker.hasPermission(42, AuthorizationChecker.RoleType.CREATE);
//        if (!isRole) {
//            throw new AccessDeniedException("정보를 등록할 권한이 없습니다.");
//        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateKeyException("이미 사용중인 아이디 입니다.");
        }

        UserEntity user = userMapper.toEntity(request);
        GroupEntity group = groupRepository.findByIdAndIsUsedTrue(request.getGroupId())
                .orElseThrow(() -> new RuntimeException("그룹 정보가 없습니다."));

        user.setEmail(request.getEmail());
        user.setSocialSecurityNumber(request.getSocialSecurityNumber());
        user.setPassword(passwordEncoder.encode(request.getEmail()));
        user.setGroup(group);
        user.setIsUsed(true);
        user.setIsHidden(false);
        user.setHireDate(request.getHireDate());
        user.setCreatedAt(LocalDateTime.now());
        user.setAddress(encryptor.encrypt(request.getAddress()));
        user.setPhone(encryptor.encrypt(request.getPhone()));

        userRepository.save(user);

        // UserSecurity 저장
        UserSecurityEntity security = new UserSecurityEntity();
        security.setUser(user);
        security.setFailPossibleCycle(5);
        security.setPwChangeDate(LocalDate.now());
        security.setPwChangeCycle(180);
        security.setFailCount(0);
        security.setIsUsed(true);

        userSecurityRepository.save(security);

        ModulePersonalRoleEntity personalRole = new ModulePersonalRoleEntity();
        for(int i=1; i<=37; i++) {
            ModuleEntity module = moduleRepository.findById(i).orElseThrow();

            personalRole.setUser(user);
            personalRole.setModule(module);
            personalRole.setIsHidden(false);

            modulePersonalRoleRepository.saveAndFlush(personalRole);
        }


    }

    /**
     * 📌 삭제
     */
    @Transactional
    public void deleteUser(int id) {

        // 삭제가 아니고 hidden 모드로 변경.

        boolean isRole = authorizationChecker.hasPermission(33, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("정보를 삭제할 권한이 없습니다.");
        }

        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 데이터가 존재하지 않습니다."));

        userLoginHistoryRepository.deleteById(entity.getId());
        entity.setIsHidden(true);
        entity.setIsUsed(false);
        userRepository.save(entity);
    }

}
