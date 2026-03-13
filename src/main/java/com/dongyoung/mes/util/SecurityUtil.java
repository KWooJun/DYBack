package com.dongyoung.mes.util;

import lombok.extern.log4j.Log4j2;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class SecurityUtil {

    public int getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() ||
                authentication.getPrincipal().equals("anonymousUser")) {
            throw new IllegalStateException("현재 로그인한 사용자가 없습니다.");
        }

        String userIdStr = authentication.getName();
//        log.info("userIdStr: {}", userIdStr);
        return Integer.parseInt(userIdStr);
    }

}