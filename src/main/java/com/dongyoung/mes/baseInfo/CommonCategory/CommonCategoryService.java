package com.dongyoung.mes.baseInfo.CommonCategory;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.baseInfo.CommonCategory.dto.InsCommonCategoryReq;
import com.dongyoung.mes.baseInfo.CommonCategory.dto.SelCommonCategoryRes;
import com.dongyoung.mes.baseInfo.CommonCategory.dto.UpdCommCategoryReq;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommonCategoryService {
    private final CommonCategoryMapper commonCategoryMapper;
    private final AuthorizationChecker authorizationChecker;

    public int InsCommonCategory(InsCommonCategoryReq req){
        boolean isRole = authorizationChecker.hasPermission(1, AuthorizationChecker.RoleType.CREATE);
        if (!isRole) {
            throw new AccessDeniedException("공통코드를 등록할 권한이 없습니다.");
        }

        return commonCategoryMapper.InsCommonCategory(req);
    }
    public int UpdCommonCategory(UpdCommCategoryReq req){
        boolean isRole = authorizationChecker.hasPermission(1, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("공통코드를 수정할 권한이 없습니다.");
        }
        return commonCategoryMapper.UpdCommonCategory(req);
    }
    public List<SelCommonCategoryRes> SelCommonCategory(){
        boolean isRole = authorizationChecker.hasPermission(1, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("공통코드를 조회할 권한이 없습니다.");
        }
        return commonCategoryMapper.SelCommonCategory();
    }
    public int UpdIsUsed(int id, int isUsed){
        boolean isRole = authorizationChecker.hasPermission(1, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("공통코드를 수정할 권한이 없습니다.");
        }
        return commonCategoryMapper.UpdIsUsed(id, isUsed);
    }
    public int DelCommonCategory(int id){
        boolean isRole = authorizationChecker.hasPermission(1, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("공통코드를 수정할 권한이 없습니다.");
        }
        return commonCategoryMapper.DelCommonCategory(id);
    }
}
