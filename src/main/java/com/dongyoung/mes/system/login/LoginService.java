package com.dongyoung.mes.system.login;

import com.dongyoung.mes.system.entity.UserEntity;
import com.dongyoung.mes.system.entity.UserLoginHistoryEntity;
import com.dongyoung.mes.system.entity.UserSecurityEntity;
import com.dongyoung.mes.system.entity.UserTokenEntity;
import com.dongyoung.mes.system.repository.UserLoginHistoryRepository;
import com.dongyoung.mes.system.repository.UserRepository;
import com.dongyoung.mes.system.repository.UserSecurityRepository;
import com.dongyoung.mes.system.repository.UserTokenRepository;
import com.dongyoung.mes.system.token.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Log4j2
@Service
@RequiredArgsConstructor
public class LoginService {

    private final FailCountUpdaterService failCountUpdaterService;

    private final UserRepository userRepository;
    private final UserTokenRepository userTokenRepository;
    private final UserLoginHistoryRepository userLoginHistoryRepository;
    private final UserSecurityRepository userSecurityRepository;

    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * 📌 로그인
     */
    @Transactional
    public LoginDTO.ResponseDTO login(LoginDTO.RequestDTO request, String clientIp) {
        UserEntity user = getUserByEmail(request.getEmail());

        if (user.getIsUsed() != null && !user.getIsUsed()) {
            throw new IllegalArgumentException("사용이 중지된 계정입니다. 관리자에게 문의하세요.");
        }

        if (user.getIsHidden() != null && user.getIsHidden().equals(Boolean.TRUE)) {
            throw new IllegalArgumentException("존재하지 않는 회원입니다.");
        }

        UserSecurityEntity sec = userSecurityRepository.findByUserId(user.getId()).orElse(null);
        boolean ignoreSecurity = sec == null || (sec.getIsUsed() != null && !sec.getIsUsed());

        if (!ignoreSecurity) {
            validatePasswordOrUpdateFail(user, request.getPassword(), clientIp, sec);
        } else {
            boolean success = passwordEncoder.matches(request.getPassword(), user.getPassword());
            if (!success) {
                throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
            }
            saveLoginHistory(user, clientIp, true);
        }

        String pwChangeStatus = ignoreSecurity ? "OK" : getPasswordChangeStatus(sec);
        String accessToken = jwtTokenProvider.createAccessToken(user.getId());
        String refreshToken = issueRefreshToken(user);

        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);

        return LoginDTO.ResponseDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .loginStatus("SUCCESS")
                .pwChange(pwChangeStatus)
                .build();
    }

    private UserEntity getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));
    }

    private void validatePasswordOrUpdateFail(UserEntity user, String rawPassword, String clientIp, UserSecurityEntity sec) {
        //  잠금 상태 확인
        if (sec.getLockedAt() != null) {
            LocalDateTime unlockTime = sec.getLockedAt().plusMinutes(5);
            LocalDateTime now = LocalDateTime.now();

            if (now.isBefore(unlockTime)) {
                long minutesLeft = java.time.Duration.between(now, unlockTime).toMinutes();
                long secondsLeft = java.time.Duration.between(now, unlockTime).toSecondsPart();

                String timeMsg = (minutesLeft > 0)
                        ? String.format("약 %d분 %d초 후에 다시 시도해주세요.", minutesLeft, secondsLeft)
                        : String.format("약 %d초 후에 다시 시도해주세요.", secondsLeft);

                throw new IllegalArgumentException("계정 보호를 위해 일정 시간 동안 로그인할 수 없습니다. " + timeMsg);
            } else {
                // 잠금 해제
                sec.setLockedAt(null);
                sec.setFailCount(0);
                userSecurityRepository.save(sec);
            }
        }

        boolean success = passwordEncoder.matches(rawPassword, user.getPassword());

        if (!success) {
            int currentFails = sec.getFailCount() != null ? sec.getFailCount() : 0;
            int updatedFails = currentFails + 1;

            boolean shouldLock = sec.getFailPossibleCycle() != null && updatedFails >= sec.getFailPossibleCycle();
            failCountUpdaterService.updateFailCount(user.getId(), updatedFails, shouldLock);

            if (shouldLock) {
                throw new IllegalArgumentException("로그인 시도 5회 이상 실패로 계정이 잠겼습니다. 5분 후 다시 시도해주세요.");
            }

            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다. (현재 실패 횟수: " + updatedFails + ")");
        }

        // 성공: 실패 횟수 초기화
        sec.setFailCount(0);
        sec.setLockedAt(null);
        userSecurityRepository.save(sec);
        saveLoginHistory(user, clientIp, true);
    }


    private String getPasswordChangeStatus(UserSecurityEntity sec) {
        if (sec == null || sec.getPwChangeDate() == null || sec.getPwChangeCycle() == null) return "OK";

        LocalDate nextChange = sec.getPwChangeDate().plusDays(sec.getPwChangeCycle());
        return LocalDate.now().isAfter(nextChange) ? "CHANGE" : "OK";
    }

    private String issueRefreshToken(UserEntity user) {
        UserTokenEntity tokenEntity = userTokenRepository.findByUserId(user.getId()).orElse(null);

        if (tokenEntity != null && jwtTokenProvider.validateToken(tokenEntity.getToken())) {
            return tokenEntity.getToken();
        }

        String newToken = jwtTokenProvider.createRefreshToken(user.getId());
        if (tokenEntity == null) {
            tokenEntity = new UserTokenEntity();
            tokenEntity.setUserId(user.getId());
        }

        tokenEntity.setToken(newToken);
        tokenEntity.setLoginAt(LocalDateTime.now());
        userTokenRepository.save(tokenEntity);
        return newToken;
    }

    private void saveLoginHistory(UserEntity user, String ip, boolean success) {
        UserLoginHistoryEntity history = UserLoginHistoryEntity.builder()
                .user(user)
                .loginDate(LocalDateTime.now())
                .loginIp(ip)
                .successLogin(success)
                .build();

        userLoginHistoryRepository.save(history);
    }

}
