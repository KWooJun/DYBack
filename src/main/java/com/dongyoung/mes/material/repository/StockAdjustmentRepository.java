package com.dongyoung.mes.material.repository;

import com.dongyoung.mes.material.entity.StockAdjustmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockAdjustmentRepository extends JpaRepository<StockAdjustmentEntity, Integer> {
    StockAdjustmentEntity findFirstByStockItemIdOrderByCreatedAtDesc(Integer stockItemId);
}
