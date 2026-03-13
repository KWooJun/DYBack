package com.dongyoung.mes.system.security;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.system.entity.UserEntity;
import com.dongyoung.mes.system.entity.UserSecurityEntity;
import com.dongyoung.mes.system.repository.UserRepository;
import com.dongyoung.mes.system.repository.UserSecurityRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SecurityService {

    private final UserSecurityRepository userSecurityRepository;

    private final ModelMapper modelMapper;
    private final AuthorizationChecker authorizationChecker;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * 📌 테이블 list 조회
     */
    @Transactional(readOnly = true)
    public List<SecurityListDTO> getList() {
        return userSecurityRepository.findAllWithSecurity();
    }


    /**
     * 📌 특정 사용자의 정보 조회
     */
    @Transactional(readOnly = true)
    public SecurityDTO.ResponseDTO getData(Integer userId) {
        boolean isRole = authorizationChecker.hasPermission(35, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("정보를 조회할 권한이 없습니다.");
        }

        UserSecurityEntity entity = userSecurityRepository.findByUser_Id(userId)
                .orElseThrow(() -> new EntityNotFoundException("해당 사용자의 보안 정보가 존재하지 않습니다."));

        SecurityDTO.ResponseDTO dto = modelMapper.map(entity, SecurityDTO.ResponseDTO.class);

        dto.setUserEmail(
                entity.getUser() != null ? entity.getUser().getEmail() : null
        );

        dto.setUserName(
                entity.getUser() != null ? entity.getUser().getUserName() : null
        );

        return dto;
    }


    /**
     * 📌 수정
     */
    @Transactional
    public void updateSecurity(Integer id, SecurityDTO.RequestDTO request) {

        boolean isRole = authorizationChecker.hasPermission(35, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("정보를 수정할 권한이 없습니다.");
        }

        UserSecurityEntity entity = userSecurityRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 사용자를 찾을 수 없습니다."));

        entity.setFailPossibleCycle(request.getFailPossibleCycle());
        entity.setPwChangeCycle(request.getPwChangeCycle());
        entity.setIsUsed(request.getIsUsed());

        userSecurityRepository.save(entity);
    }


    @Transactional
    public void resetPw(Integer userId) {
        // 사용자 조회
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("해당 사용자가 존재하지 않습니다."));

        // 이메일 = 초기 비밀번호
        String rawPassword = user.getEmail();
        String encodedPassword = passwordEncoder.encode(rawPassword);

        user.setPassword(encodedPassword);
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);
    }


}
