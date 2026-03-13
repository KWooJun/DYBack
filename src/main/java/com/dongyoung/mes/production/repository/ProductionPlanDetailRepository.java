package com.dongyoung.mes.production.repository;

import com.dongyoung.mes.production.entity.ProductionPlanDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductionPlanDetailRepository extends JpaRepository<ProductionPlanDetailEntity, Integer> {
    ProductionPlanDetailEntity findByWorkSerialNumber(String workSerialNumber);
    @Query("SELECT MAX(p.planSerialNumber) FROM ProductionPlanDetailEntity p WHERE p.planSerialNumber LIKE :prefix%")
    String findMaxSerialNumberByPrefix(@Param("prefix") String prefix);

    @Query("SELECT MAX(p.workSerialNumber) FROM ProductionPlanDetailEntity p WHERE p.workSerialNumber LIKE :prefix%")
    String findMaxWorkSerialNumberByPrefix(@Param("prefix") String prefix);

}
