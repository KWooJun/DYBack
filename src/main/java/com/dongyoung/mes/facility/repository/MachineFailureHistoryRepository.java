package com.dongyoung.mes.facility.repository;

import com.dongyoung.mes.facility.entity.MachineFailureHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MachineFailureHistoryRepository extends JpaRepository<MachineFailureHistoryEntity, Integer> {
}
