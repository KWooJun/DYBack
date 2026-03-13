package com.dongyoung.mes.system.repository;

import com.dongyoung.mes.system.entity.ModuleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ModuleRepository extends JpaRepository<ModuleEntity, Integer> {
    @Query("SELECT m FROM ModuleEntity m WHERE m.id >= 11 ORDER BY m.sortOrder ASC")
    List<ModuleEntity> findAllModulesFrom11();
}
