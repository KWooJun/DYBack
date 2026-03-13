package com.dongyoung.mes.material.paymentManagement;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.material.MaterialMapper;
import com.dongyoung.mes.material.entity.StockItemEntity;
import com.dongyoung.mes.material.paymentManagement.dto.PMReq;
import com.dongyoung.mes.material.paymentManagement.dto.PMRes;
import com.dongyoung.mes.material.repository.StockItemRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentManagementService {
    private final StockItemRepository stockItemRepository;
    private final MaterialMapper materialMapper;
    private final AuthorizationChecker authorizationChecker;

    // 수정
    @Transactional
    public void update(PMReq req) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(12, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("재고관리 정보를 수정할 권한이 없습니다.");
        }

        if(req.getId() == null || req.getId() == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        StockItemEntity item = stockItemRepository.findById(req.getId()).orElseThrow();
        item.setStockUnit(req.getStockUnit());
        item.setMinimumAmount(req.getMinimumAmount());
        item.setNote(req.getNote());

        stockItemRepository.saveAndFlush(item);
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(12, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("재고관리 정보를 삭제할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        StockItemEntity item = stockItemRepository.findById(id).orElseThrow();
        item.setMinimumAmount(null);
        item.setNote(null);

        stockItemRepository.saveAndFlush(item);
    }

    // 조회
    @Transactional
    public List<PMRes> getPaymentManagementList() {

        boolean isRole = authorizationChecker.hasPermission(12, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("재고관리 정보를 조회할 권한이 없습니다.");
        }

        List<PMRes> list = materialMapper.getPaymentManagementList();
        for(PMRes res : list) {
            String spec = String.format(res.getWidth() + "*" + res.getDepth() + "*" + res.getHeight(), res.getSpec());
            res.setSpec(spec);
        }
        return materialMapper.getPaymentManagementList();
    }
}
