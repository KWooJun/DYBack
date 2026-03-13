package com.dongyoung.mes.facility.repository;

import com.dongyoung.mes.facility.entity.MachineEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MachineRepository extends JpaRepository<MachineEntity, Integer> {
}
