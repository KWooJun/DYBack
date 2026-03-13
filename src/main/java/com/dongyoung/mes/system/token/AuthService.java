package com.dongyoung.mes.system.token;

import com.dongyoung.mes.system.entity.UserTokenEntity;
import com.dongyoung.mes.system.repository.UserTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtTokenProvider jwtTokenProvider;
    private final UserTokenRepository userTokenRepository;

    public String refreshAccessToken(String refreshToken) {
        if (!jwtTokenProvider.validateToken(refreshToken)) {
            throw new IllegalArgumentException("유효하지 않은 리프레시 토큰입니다.");
        }

        String userId = jwtTokenProvider.getUserId(refreshToken);
        UserTokenEntity tokenEntity = userTokenRepository.findByUserId(Integer.parseInt(userId))
                .orElseThrow(() -> new IllegalArgumentException("토큰 정보 없음"));

        if (!tokenEntity.getToken().equals(refreshToken)) {
            throw new IllegalArgumentException("저장된 토큰과 일치하지 않습니다.");
        }

        return jwtTokenProvider.createAccessToken(Integer.parseInt(userId));
    }
}
