package com.dongyoung.mes.baseInfo.repository;

import com.dongyoung.mes.baseInfo.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
    ProductEntity findByProductName(String productName);
}
