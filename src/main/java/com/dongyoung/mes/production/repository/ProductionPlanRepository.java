package com.dongyoung.mes.production.repository;

import com.dongyoung.mes.production.entity.ProductionPlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductionPlanRepository extends JpaRepository<ProductionPlanEntity, Integer> {
}
