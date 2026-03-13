package com.dongyoung.mes.baseInfo.repository;

import com.dongyoung.mes.baseInfo.entity.InfoCommonCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface InfoCommonCategoryRepository extends JpaRepository<InfoCommonCategoryEntity, Integer> {

    Optional<InfoCommonCategoryEntity> findByIdAndIsUsedTrue(Integer id);
}
