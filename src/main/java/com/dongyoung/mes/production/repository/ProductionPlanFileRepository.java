package com.dongyoung.mes.production.repository;

import com.dongyoung.mes.production.entity.ProductionPlanFileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductionPlanFileRepository extends JpaRepository <ProductionPlanFileEntity, Integer> {
    List<ProductionPlanFileEntity> findByProductionPlanId(Integer planId);
}
