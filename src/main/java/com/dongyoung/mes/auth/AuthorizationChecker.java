package com.dongyoung.mes.auth;

import com.dongyoung.mes.system.entity.UserEntity;
import com.dongyoung.mes.system.repository.ModuleGroupRoleRepository;
import com.dongyoung.mes.system.repository.UserRepository;
import com.dongyoung.mes.system.token.JwtTokenProvider;
import com.dongyoung.mes.util.SecurityUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class AuthorizationChecker {

    // 현재 로그인을 한 유저의 토큰을 이용해서 사용자의 모듈 권한 분석 메서드

    /**
     * 사용법
     * 검사할 곳에 아래 코드 작성한다.
        boolean result = authorizationChecker.hasPermission([moduleId], [RoleType.]);

     * [moduleId] : module_id값 (fk로 연결된 값)
     * [RoleType.] : 뒤에 권한 붙이면 됨
     *    EX) RoleType.MASTER, RoleType.CREATE, RoleType.READ, RoleType.UPDATE, RoleType.DELETE
     */

    private final HttpServletRequest request;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;
    private final ModuleGroupRoleRepository moduleGroupRoleRepository;
    private final SecurityUtil securityUtil;


    // 특정 그룹에 속해있는지
    public boolean hasGroup(int currentUserId, String groupName) {
        return userRepository.findWithGroupById(currentUserId)
                .map(user ->
                        user.getGroup() != null &&
                                groupName.equals(user.getGroup().getGroupName())
                )
                .orElse(false);
    }

    // 특정 그룹에 속해있는지 여러개 check
    public boolean hasAnyGroup(int currentUserId, String... groupNames) {
        return userRepository.findWithGroupById(currentUserId)
                .map(user ->
                        user.getGroup() != null &&
                                Arrays.stream(groupNames)
                                        .anyMatch(g -> g.equals(user.getGroup().getGroupName()))
                )
                .orElse(false);
    }

    public enum RoleType {
        READ, CREATE, UPDATE, DELETE
    }


    /**
     *  현재 로그인한 사용자가 해당 모듈에 대해 지정된 권한을 가지고 있는지 확인
     */
    public boolean hasPermission(int moduleId, RoleType roleType) {
        String token = extractToken();
        if (token == null || !jwtTokenProvider.validateToken(token)) {
            return false;
        }

        int userId = Integer.parseInt(jwtTokenProvider.getUserId(token));

        UserEntity user = userRepository.findWithGroupById(userId)
                .orElse(null);

        if (user == null || user.getGroup() == null) {
            return false;
        }

        int groupId = user.getGroup().getId();

        return moduleGroupRoleRepository
                .findByGroupIdAndModuleId(groupId, moduleId)
                .map(role -> switch (roleType) {
                    case READ -> role.getReadRole();
                    case CREATE -> role.getCreateRole();
                    case UPDATE -> role.getUpdateRole();
                    case DELETE -> role.getDeleteRole();
                })
                .orElse(false);
    }

    private String extractToken() {
        String bearer = request.getHeader("Authorization");
        if (bearer != null && bearer.startsWith("Bearer ")) {
            return bearer.substring(7);
        }
        return null;
    }


}
