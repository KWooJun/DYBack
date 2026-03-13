package com.dongyoung.mes.facility.repository;

import com.dongyoung.mes.facility.entity.MachineHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MachineHistoryRepository extends JpaRepository<MachineHistoryEntity, Integer> {
    void deleteNoteById(Integer id);
}
