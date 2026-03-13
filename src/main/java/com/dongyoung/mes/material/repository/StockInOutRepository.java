package com.dongyoung.mes.material.repository;

import com.dongyoung.mes.material.entity.StockInOutEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockInOutRepository extends JpaRepository<StockInOutEntity, Integer> {
    void deleteNoteById(Integer id);
}
