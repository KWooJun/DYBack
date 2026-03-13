package com.dongyoung.mes.pop.inout;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.material.entity.StockInOutEntity;
import com.dongyoung.mes.material.entity.StockItemEntity;
import com.dongyoung.mes.material.repository.StockInOutRepository;
import com.dongyoung.mes.material.repository.StockItemRepository;
import com.dongyoung.mes.pop.PopMapper;
import com.dongyoung.mes.pop.inout.dto.*;
import jakarta.servlet.http.HttpServletResponse;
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
public class InoutService {
    private final StockItemRepository stockItemRepository;
    private final StockInOutRepository stockInOutRepository;
    private final PopMapper popMapper;
    private final AuthorizationChecker authorizationChecker;

    // 등록 & 수정
    @Transactional
    public void upsert(HttpServletResponse response, InOutReq req) throws Exception {
        if(req.getId() == null) {

            boolean isRole = authorizationChecker.hasPermission(28, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("입고/출고 정보를 등록할 권한이 없습니다.");
            }

            StockInOutEntity entity = new StockInOutEntity();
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
            entity.setStockItemId(itemInfo.getId());
            entity.setUserName(req.getUserName());
            entity.setStockInOut(req.getStockInOut());

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime dateTime = LocalDateTime.parse(req.getInoutDate(), formatter)
                    .truncatedTo(java.time.temporal.ChronoUnit.SECONDS);
            entity.setInoutDate(dateTime);

            entity.setQuantity(req.getQuantity());
            entity.setUnitAmount(req.getUnitAmount());
            entity.setNote(req.getNote());
            entity.setCreatedAt(LocalDateTime.now());
            entity.setLotNumber(req.getLotNumber());
            entity.setSpec(spec);

            stockInOutRepository.saveAndFlush(entity);

            StockItemEntity item = stockItemRepository.findById(itemInfo.getId()).orElseThrow();
            if(req.getStockInOut().equals("입고")) {
                item.setStockAmount(item.getStockAmount() + req.getQuantity());
            } else {
                item.setStockAmount(item.getStockAmount() - req.getQuantity());
            }

            item.setUnitAmount(req.getUnitAmount());

            stockItemRepository.saveAndFlush(item);
        } else {

            boolean isRole = authorizationChecker.hasPermission(28, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("입고/출고 정보를 수정할 권한이 없습니다.");
            }
            
            StockInOutEntity entity = stockInOutRepository.findById(req.getId()).orElseThrow();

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
            entity.setStockItemId(itemInfo.getId());
            entity.setUserName(req.getUserName());
            entity.setStockInOut(req.getStockInOut());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime dateTime = LocalDateTime.parse(req.getInoutDate(), formatter)
                    .truncatedTo(java.time.temporal.ChronoUnit.SECONDS);
            entity.setInoutDate(dateTime);

            entity.setQuantity(req.getQuantity());
            entity.setNote(req.getNote());
            entity.setCreatedAt(LocalDateTime.now());
            entity.setSpec(req.getSpec());
            if(req.getStockCategory().equals("원자재")) {
                entity.setUnitAmount(req.getUnitAmount());
                entity.setLotNumber(req.getLotNumber());
            }

            stockInOutRepository.saveAndFlush(entity);

            StockItemEntity item = stockItemRepository.findById(itemInfo.getId()).orElseThrow();
            if(req.getStockInOut().equals("입고")) {
                item.setStockAmount(item.getStockAmount() + req.getQuantity());
            } else {
                item.setStockAmount(item.getStockAmount() - req.getQuantity());
            }

            item.setUnitAmount(req.getUnitAmount());

            stockItemRepository.saveAndFlush(item);
        }
    }

    // 삭제
    @Transactional
    public void delete(Integer id) throws Exception {
        
        boolean isRole = authorizationChecker.hasPermission(28, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("입고/출고 정보를 삭제할 권한이 없습니다.");
        }
        
        if(id == null || id == 0) {
            throw new BadRequestException("잘못된 정보입니다.");
        }

        StockInOutEntity entity = stockInOutRepository.findById(id).orElseThrow();
        StockItemEntity item = stockItemRepository.findById(entity.getStockItemId()).orElseThrow();

        if(entity.getStockInOut().equals("입고")) {
            item.setStockAmount(item.getStockAmount() - entity.getQuantity());
        } else {
            item.setStockAmount(item.getStockAmount() + entity.getQuantity());
        }

        stockItemRepository.saveAndFlush(item);
        stockInOutRepository.deleteNoteById(id);
    }

    // 조회
    @Transactional
    public List<InOutRes> getInOutList() {

        boolean isRole = authorizationChecker.hasPermission(28, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("입고/출고 정보를 조회할 권한이 없습니다.");
        }

        List<InOutRes> list = popMapper.getInOutList();
        for(InOutRes res : list) {
            String spec = String.format(res.getWidth() + " * " + res.getHeight() + " * " + res.getDepth(), res.getWidth(), res.getHeight(), res.getDepth());
            res.setSpec(spec);
        }
        return list;
    }

    // 재고 정보 가져오기(원자재)
    @Transactional
    public List<ItemInfoRes> getItemInfo() {
        return popMapper.getItemInfo();
    }

    // 재고 정보 가져오기(원자재 제외 모두)
    @Transactional
    public List<ItemInfoRes> getItemInfo2() {
        return popMapper.getItemInfo2();
    }

    // 품명에 따라 스펙 보여주기
    @Transactional
    public List<GetSpecByItemName> getSpec(String itemName) {
        List<GetSpecByItemName> list = popMapper.getSpec(itemName);
        for(GetSpecByItemName res : list) {
            String spec = String.format(res.getWidth() + " * " + res.getHeight() + " * " + res.getDepth(), res.getWidth(), res.getHeight(), res.getDepth());
            res.setSpec(spec);
        }
        return popMapper.getSpec(itemName);
    }

    // 제품명 & 스펙으로 찾기
    @Transactional
    public FindUnitRes findItem(String itemName, String spec) {
        Double width = null, depth = null, height = null;
        if (spec != null && spec.contains("*")) {
            String[] parts = spec.split("\\*");
            if (parts.length >= 3) {
                width  = Double.valueOf(parts[0].trim());
                depth  = Double.valueOf(parts[1].trim());
                height = Double.valueOf(parts[2].trim());
            }
        }

        return popMapper.findItem(itemName, width, depth, height);
    }

}
