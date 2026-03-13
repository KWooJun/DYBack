package com.dongyoung.mes.production.repository;

import com.dongyoung.mes.production.entity.ProductionPlanDetailFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductionPlanDetailFileRepository extends JpaRepository<ProductionPlanDetailFile, Integer> {
    List<ProductionPlanDetailFile> findByProductionPlanDetailId(Integer planDetailId);
}
