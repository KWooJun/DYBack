package com.dongyoung.mes.system.logout;

import com.dongyoung.mes.system.repository.UserTokenRepository;
import com.dongyoung.mes.system.token.JwtTokenProvider;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
@RequiredArgsConstructor
public class LogoutService {

    private final JwtTokenProvider jwtTokenProvider;
    private final UserTokenRepository userTokenRepository;

    @Transactional
    public void logout(String refreshToken) {
        if (!jwtTokenProvider.validateToken(refreshToken)) {
            throw new IllegalArgumentException("유효하지 않은 토큰입니다.");
        }

        String userIdStr = jwtTokenProvider.getUserId(refreshToken);
        int userId = Integer.parseInt(userIdStr);

        userTokenRepository.deleteByUserId(userId);
        log.info("로그아웃 완료 - userId: {}", userId);
    }



}