package com.dongyoung.mes.quality.repository;

import com.dongyoung.mes.quality.entity.QualityTestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface QualityTestRepository extends JpaRepository<QualityTestEntity, Integer> {
    Optional<QualityTestEntity> findTopByTestSerialNumberStartingWithOrderByTestSerialNumberDesc(String prefix);
}
