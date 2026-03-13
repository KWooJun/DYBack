package com.dongyoung.mes.system.login;

import com.dongyoung.mes.system.entity.UserSecurityEntity;
import com.dongyoung.mes.system.repository.UserSecurityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class FailCountUpdaterService {
    private final UserSecurityRepository userSecurityRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void updateFailCount(int userId, int failCount, boolean lock) {
        UserSecurityEntity sec = userSecurityRepository.findByUser_Id(userId)
                .orElseThrow(() -> new IllegalArgumentException("보안 정보가 없습니다."));
        sec.setFailCount(failCount);
        if (lock) {
            sec.setLockedAt(LocalDateTime.now());
        }
        userSecurityRepository.save(sec);
    }

}
