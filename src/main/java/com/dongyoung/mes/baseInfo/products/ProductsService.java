package com.dongyoung.mes.baseInfo.products;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.baseInfo.entity.ProductEntity;
import com.dongyoung.mes.baseInfo.entity.RawMaterialEntity;
import com.dongyoung.mes.baseInfo.products.dto.*;
import com.dongyoung.mes.baseInfo.repository.ProductRepository;
import com.dongyoung.mes.material.entity.StockItemEntity;
import com.dongyoung.mes.material.repository.StockItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductsService {
    private final ProductsMapper productsMapper;
    private final StockItemRepository stockItemRepository;
    private final ProductRepository productRepository;
    private final AuthorizationChecker authorizationChecker;

    // 제품마스터 등록
    public int postProducts(InsProductReq req){
        boolean isRole = authorizationChecker.hasPermission(2, AuthorizationChecker.RoleType.CREATE);
        if (!isRole) {
            throw new AccessDeniedException("제품마스터를 등록할 권한이 없습니다.");
        }

        StockItemEntity item = new StockItemEntity();

        item.setStockCategory("완제품");
        item.setItemName(req.getProductName());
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

        return productsMapper.InsProducts(req);
    }

    // 제품마스터 수정
    public int putProducts(UpdProductReq req){
        boolean isRole = authorizationChecker.hasPermission(2, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("제품마스터를 수정할 권한이 없습니다.");
        }
        ProductEntity product = productRepository.findById(req.getId()).orElseThrow();
        StockItemEntity item = stockItemRepository.findByItemNameAndWidthAndDepthAndHeight(product.getProductName(), product.getWidth(), product.getDepth(), product.getHeight());
        
        item.setItemName(req.getProductName());
        item.setWidth(req.getWidth());
        item.setHeight(req.getHeight());
        item.setDepth(req.getDepth());
        item.setUnit(req.getUnit());
        item.setCreatedAt(LocalDateTime.now());
        item.setMinimumAmount(null);

        stockItemRepository.saveAndFlush(item);
        
        return productsMapper.UpdProducts(req);
    }

    // 제품마스터 조회
    public List<SelProductReq> selProducts(){
        boolean isRole = authorizationChecker.hasPermission(2, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("제품마스터를 조회할 권한이 없습니다.");
        }
        return productsMapper.SelProducts();
    }

    // 제품마스터 삭제
    public int DelProducts(int id){
        boolean isRole = authorizationChecker.hasPermission(2, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("제품마스터를 수정할 권한이 없습니다.");
        }
        // 재고도 삭제
        ProductEntity product = productRepository.findById(id).orElseThrow();
        StockItemEntity stockItem = stockItemRepository.findByItemNameAndWidthAndDepthAndHeight(product.getProductName(), product.getWidth(), product.getDepth(), product.getHeight());
        stockItemRepository.delete(stockItem);

        return productsMapper.DelProducts(id);
    }

    public List<SelCategoryName> SelCategoryName(){
        return productsMapper.SelCategoryName();
    }
    public List<SelMaterialsName> SelMaterialsName(){
        return productsMapper.SelMaterialsName();
    }
}
