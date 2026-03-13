package com.dongyoung.mes.material.repository;

import com.dongyoung.mes.material.entity.StockItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockItemRepository extends JpaRepository<StockItemEntity, Integer> {
    StockItemEntity findByItemNameAndWidthAndDepthAndHeight(String productName, Double width, Double depth, Double height);
    StockItemEntity findFirstByItemNameAndWidthAndDepthAndHeight(String productName, Double width, Double depth, Double height);


    void deleteByItemNameAndWidthAndDepthAndHeight(String itemName, Double width, Double depth, Double height);

    void deleteNoteById(Integer id);
}
