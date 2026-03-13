package com.dongyoung.mes.production.repository;

import com.dongyoung.mes.production.entity.ProductionOperatingProceduresFileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductionOperatingProceduresFileRepository extends JpaRepository<ProductionOperatingProceduresFileEntity, Integer> {
    List<ProductionOperatingProceduresFileEntity> findAllByProceduresId(Integer id);
}
