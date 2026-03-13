package com.dongyoung.mes.baseInfo.rawMaterials;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.baseInfo.entity.RawMaterialEntity;
import com.dongyoung.mes.baseInfo.rawMaterials.dto.InsRawMaterialsReq;
import com.dongyoung.mes.baseInfo.rawMaterials.dto.SelMaterialName;
import com.dongyoung.mes.baseInfo.rawMaterials.dto.SelRawMaterialsRes;
import com.dongyoung.mes.baseInfo.rawMaterials.dto.UpdRawMaterialsReq;
import com.dongyoung.mes.baseInfo.repository.RawMaterialRepository;
import com.dongyoung.mes.material.entity.StockItemEntity;
import com.dongyoung.mes.material.repository.StockItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RawMaterialsService {
    private final RawMaterialsMapper rawMaterialsMapper;
    private final StockItemRepository stockItemRepository;
    private final RawMaterialRepository rawMaterialRepository;
    private final AuthorizationChecker authorizationChecker;

    public int InsRawMaterials(InsRawMaterialsReq req){
        boolean isRole = authorizationChecker.hasPermission(4, AuthorizationChecker.RoleType.CREATE);
        if (!isRole) {
            throw new AccessDeniedException("원자재를 등록할 권한이 없습니다.");
        }
        StockItemEntity item = new StockItemEntity();

        item.setStockCategory(req.getCategory());
        item.setItemName(req.getMaterialsName());
        item.setWidth(req.getWidth());
        item.setHeight(req.getHeight());
        item.setDepth(req.getDepth());
        item.setUnit(req.getUnit());
        item.setCreatedAt(LocalDateTime.now());
        item.setMinimumAmount(null);
        item.setUnitAmount(0);
        item.setStockAmount(0d);
        item.setMinimumAmount(0d);
        item.setStockUnit(null);

        stockItemRepository.saveAndFlush(item);

        return rawMaterialsMapper.InsRawMaterials(req);
    }

    public int UpdRawMaterials(UpdRawMaterialsReq req){
        boolean isRole = authorizationChecker.hasPermission(4, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("원자재를 수정할 권한이 없습니다.");
        }
        RawMaterialEntity rawMaterial = rawMaterialRepository.findById(req.getId()).orElseThrow();
        StockItemEntity item = stockItemRepository.findFirstByItemNameAndWidthAndDepthAndHeight(rawMaterial.getMaterialsName(), rawMaterial.getWidth(), rawMaterial.getDepth(), rawMaterial.getHeight());

        item.setStockCategory(req.getCategory());
        item.setItemName(req.getMaterialsName());
        item.setWidth(req.getWidth());
        item.setHeight(req.getHeight());
        item.setDepth(req.getDepth());
        item.setUnit(req.getUnit());
        item.setCreatedAt(LocalDateTime.now());
        item.setMinimumAmount(null);

        stockItemRepository.saveAndFlush(item);

        return rawMaterialsMapper.UpdRawMaterials(req);
    }

    public List<SelRawMaterialsRes> SelRawMaterials(){
        boolean isRole = authorizationChecker.hasPermission(4, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("원자재를 조회할 권한이 없습니다.");
        }
        return rawMaterialsMapper.SelRawMaterials();
    }

    public int DelRawMaterials(int id){
        boolean isRole = authorizationChecker.hasPermission(4, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("원자재를 수정할 권한이 없습니다.");
        }
        // 재고도 삭제
        RawMaterialEntity rawMaterial = rawMaterialRepository.findById(id).orElseThrow();
        StockItemEntity stockItem = stockItemRepository.findByItemNameAndWidthAndDepthAndHeight(rawMaterial.getMaterialsName(), rawMaterial.getWidth(), rawMaterial.getDepth(), rawMaterial.getHeight());
        stockItemRepository.delete(stockItem);

        return rawMaterialsMapper.DelRawMaterials(id);
    }
    public List<SelMaterialName> SelMaterialName(){
        return rawMaterialsMapper.SelMaterialName();
    }
}
