package com.dongyoung.mes.baseInfo.contractor;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.baseInfo.contractor.dto.InsContractorReq;
import com.dongyoung.mes.baseInfo.contractor.dto.SelContractorRes;
import com.dongyoung.mes.baseInfo.contractor.dto.UpdContractorReq;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContractorService {
    private final ContractorMapper contractorMapper;
    private final AuthorizationChecker authorizationChecker;

    public int InsContractor(InsContractorReq req){
        boolean isRole = authorizationChecker.hasPermission(3, AuthorizationChecker.RoleType.CREATE);
        if (!isRole) {
            throw new AccessDeniedException("거래처를 등록할 권한이 없습니다.");
        }
        return contractorMapper.InsContractor(req);
    }
    public int UpdContractor(UpdContractorReq req){
        boolean isRole = authorizationChecker.hasPermission(3, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("거래처를 수정할 권한이 없습니다.");
        }
        return contractorMapper.UpdContractor(req);
    }
    public List<SelContractorRes> SelContractor(){
        boolean isRole = authorizationChecker.hasPermission(3, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("거래처를 수정할 권한이 없습니다.");
        }
        return contractorMapper.SelContractor();
    }
    public int DelContractor(int id){
        boolean isRole = authorizationChecker.hasPermission(3, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("거래처를 삭제할 권한이 없습니다.");
        }
        return contractorMapper.DelContractor(id);
    }
}
