package com.dongyoung.mes.quality.repository;

import com.dongyoung.mes.quality.entity.QualityTestFileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QualityTestFileRepository extends JpaRepository<QualityTestFileEntity, Integer> {
    List<QualityTestFileEntity> findByQualityTestId(Integer qualityTestId);
}
