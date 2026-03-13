package com.dongyoung.mes.material.adjustment;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.material.MaterialMapper;
import com.dongyoung.mes.material.adjustment.dto.AdjustmentDetailRes;
import com.dongyoung.mes.material.adjustment.dto.AdjustmentReq;
import com.dongyoung.mes.material.adjustment.dto.AdjustmentRes;
import com.dongyoung.mes.material.entity.StockAdjustmentEntity;
import com.dongyoung.mes.material.entity.StockItemEntity;
import com.dongyoung.mes.material.repository.StockAdjustmentRepository;
import com.dongyoung.mes.material.repository.StockItemRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdjustmentService {
    private final StockAdjustmentRepository stockAdjustmentRepository;
    private final StockItemRepository stockItemRepository;
    private final MaterialMapper materialMapper;
    private final AuthorizationChecker authorizationChecker;

    // 등록 & 수정
    @Transactional
    public void upsert(HttpServletResponse response, AdjustmentReq req) throws Exception {
        if(req.getStockItemId() == null || req.getStockItemId() == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        if(req.getId() == null || req.getId() == 0) {

            boolean isRole = authorizationChecker.hasPermission(13, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("재고조정 정보를 등록할 권한이 없습니다.");
            }

            StockAdjustmentEntity adjustment = new StockAdjustmentEntity();
            StockItemEntity stockItem = stockItemRepository.findById(req.getStockItemId()).orElseThrow();

            adjustment.setStockItemId(stockItem.getId());
            adjustment.setUserName(req.getUserName());
            adjustment.setBeforeAmount(stockItem.getStockAmount());
            adjustment.setChangeAmount(req.getChangeAmount());
            adjustment.setChangeReason(req.getChangeReason());
            adjustment.setNote(req.getNote());
            adjustment.setCreatedAt(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));

            stockAdjustmentRepository.saveAndFlush(adjustment);

            StockItemEntity item = stockItemRepository.findById(req.getStockItemId()).orElseThrow();
            item.setStockAmount(req.getChangeAmount());

            stockItemRepository.saveAndFlush(item);
        } else {

            boolean isRole = authorizationChecker.hasPermission(13, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("재고조정 정보를 수정할 권한이 없습니다.");
            }

            StockAdjustmentEntity adjustment = stockAdjustmentRepository.findById(req.getId()).orElseThrow();

            adjustment.setChangeAmount(req.getChangeAmount());
            adjustment.setChangeReason(req.getChangeReason());
            adjustment.setNote(req.getNote());

            stockAdjustmentRepository.saveAndFlush(adjustment);

            StockItemEntity item = stockItemRepository.findById(req.getStockItemId()).orElseThrow();
            item.setStockAmount(req.getChangeAmount());

            stockItemRepository.saveAndFlush(item);
        }
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(13, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("재고조정 정보를 삭제할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        StockAdjustmentEntity adjustment = stockAdjustmentRepository.findById(id).orElseThrow();
        StockItemEntity item = stockItemRepository.findById(adjustment.getStockItemId()).orElseThrow();
        item.setStockAmount(adjustment.getBeforeAmount());
        stockItemRepository.saveAndFlush(item);

        stockAdjustmentRepository.deleteById(id);
    }

    // 재고 목록 조회
    @Transactional
    public List<AdjustmentRes> getMaterialList() {

        boolean isRole = authorizationChecker.hasPermission(13, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("재고조정 정보를 조회할 권한이 없습니다.");
        }

        List<AdjustmentRes> list = materialMapper.getMaterialList();
        for(AdjustmentRes res : list) {
            String spec = String.format(res.getWidth() + " * " + res.getDepth() + " * " + res.getHeight());
            res.setSpec(spec);
        }
        return materialMapper.getMaterialList();
    }

    // 조정 이력 조회
    @Transactional
    public List<AdjustmentDetailRes> getAdjustList(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(13, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("재고조정 정보를 조회할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }
        return materialMapper.getAdjustList(id);
    }
}
