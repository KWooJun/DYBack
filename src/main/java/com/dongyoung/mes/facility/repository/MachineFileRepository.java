package com.dongyoung.mes.facility.repository;

import com.dongyoung.mes.facility.entity.MachineFileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MachineFileRepository extends JpaRepository<MachineFileEntity, Integer> {
    List<MachineFileEntity> findByMachineId(Integer machineId);
}
