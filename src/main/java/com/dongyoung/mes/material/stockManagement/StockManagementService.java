package com.dongyoung.mes.material.stockManagement;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.material.MaterialMapper;
import com.dongyoung.mes.material.entity.StockInOutEntity;
import com.dongyoung.mes.material.entity.StockItemEntity;
import com.dongyoung.mes.material.repository.StockInOutRepository;
import com.dongyoung.mes.material.repository.StockItemRepository;
import com.dongyoung.mes.material.stockManagement.dto.ItemName;
import com.dongyoung.mes.material.stockManagement.dto.SMReq;
import com.dongyoung.mes.material.stockManagement.dto.SMRes;
import com.dongyoung.mes.pop.PopMapper;
import com.dongyoung.mes.pop.inout.dto.FindUnitRes;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StockManagementService {
    private final StockInOutRepository stockInOutRepository;
    private final StockItemRepository stockItemRepository;
    private final MaterialMapper materialMapper;
    private final PopMapper popMapper;
    private final AuthorizationChecker authorizationChecker;

    // 등록 & 수정
    @Transactional
    public void upsert(SMReq req) throws Exception {
        String spec = req.getSpec();

        Double width = null, depth = null, height = null;

        if (spec != null && spec.contains("*")) {
            String[] parts = spec.split("\\*");
            if (parts.length >= 3) {
                width  = Double.valueOf(parts[0].trim());
                depth  = Double.valueOf(parts[1].trim());
                height = Double.valueOf(parts[2].trim());
            }
        }

        FindUnitRes itemInfo = popMapper.findItem(req.getItemName(), width, depth, height);

        if(itemInfo.getId() == null || itemInfo.getId() == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        if(req.getId() == null || req.getId() == 0) {

            boolean isRole = authorizationChecker.hasPermission(11, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("수불관리 정보를 등록할 권한이 없습니다.");
            }

            StockInOutEntity entity = new StockInOutEntity();
            entity.setStockItemId(itemInfo.getId());
            entity.setUserName(req.getUserName());
            entity.setStockInOut(req.getStockInOut());
            entity.setInoutDate(LocalDateTime.parse(req.getInoutDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            entity.setSpec(req.getSpec());
            entity.setQuantity(req.getQuantity());
            entity.setUnitAmount(req.getUnitAmount());
            entity.setNote(req.getNote());
            entity.setCreatedAt(LocalDateTime.now());

            stockInOutRepository.saveAndFlush(entity);

            StockItemEntity item = stockItemRepository.findById(itemInfo.getId()).orElseThrow();
            if(req.getStockInOut().equals("입고")) {
                item.setStockAmount(item.getStockAmount() + req.getQuantity());
            } else {
                item.setStockAmount(item.getStockAmount() - req.getQuantity());
            }

            stockItemRepository.saveAndFlush(item);
        } else {

            boolean isRole = authorizationChecker.hasPermission(11, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("수불관리 정보를 수정할 권한이 없습니다.");
            }

            StockInOutEntity entity = stockInOutRepository.findById(req.getId()).orElseThrow();

            // 기존 아이템에서 수량 되돌리기
            StockItemEntity oldItem = stockItemRepository.findById(entity.getStockItemId()).orElseThrow();
            if(entity.getStockInOut().equals("입고")) {
                oldItem.setStockAmount(oldItem.getStockAmount() - entity.getQuantity());
            } else {
                oldItem.setStockAmount(oldItem.getStockAmount() + entity.getQuantity());
            }
            stockItemRepository.saveAndFlush(oldItem);

            // entity 업데이트
            entity.setStockItemId(itemInfo.getId());
            entity.setUserName(req.getUserName());
            entity.setStockInOut(req.getStockInOut());
            entity.setInoutDate(LocalDateTime.parse(req.getInoutDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            entity.setSpec(req.getSpec());
            entity.setQuantity(req.getQuantity());
            entity.setUnitAmount(req.getUnitAmount());
            entity.setNote(req.getNote());
            stockInOutRepository.saveAndFlush(entity);

            // 새 아이템에 수량 반영 (같은 아이템이어도 새로 조회)
            StockItemEntity newItem = stockItemRepository.findById(itemInfo.getId()).orElseThrow();
            if(req.getStockInOut().equals("입고")) {
                newItem.setStockAmount(newItem.getStockAmount() + req.getQuantity());
            } else {
                newItem.setStockAmount(newItem.getStockAmount() - req.getQuantity());
            }
            stockItemRepository.saveAndFlush(newItem);
        }
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {

        boolean isRole = authorizationChecker.hasPermission(11, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("수불관리 정보를 삭제할 권한이 없습니다.");
        }

        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        StockInOutEntity entity = stockInOutRepository.findById(id).orElseThrow();
        StockItemEntity item = stockItemRepository.findById(entity.getStockItemId()).orElseThrow();
        if(entity.getStockInOut().equals("입고")){
            item.setStockAmount(item.getStockAmount() - entity.getQuantity());
        } else {
            item.setStockAmount(item.getStockAmount() + entity.getQuantity());
        }

        stockItemRepository.saveAndFlush(item);

        stockInOutRepository.deleteById(id);
    }

    // 조회
    @Transactional
    public List<SMRes> getStockManageList() {

        boolean isRole = authorizationChecker.hasPermission(11, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("수불관리 정보를 조회할 권한이 없습니다.");
        }

        return materialMapper.getStockManageList();
    }

    // 재고 구분에 맞게 품명 가져오기
    @Transactional
    public List<ItemName> getItemName(String stockCategory) {

        boolean isRole = authorizationChecker.hasPermission(11, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("수불관리 정보를 조회할 권한이 없습니다.");
        }

        return materialMapper.getItemName(stockCategory);
    }
}
