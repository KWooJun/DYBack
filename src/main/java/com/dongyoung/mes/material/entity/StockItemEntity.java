package com.dongyoung.mes.material.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "stock_item")
public class StockItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String stockCategory;

    @Column
    private String itemName;

    @Column
    private Double width;

    @Column
    private Double depth;

    @Column
    private Double height;

    @Column
    private String unit;

    @Column
    private Double stockAmount;

    @Column
    private String stockUnit;

    @Column
    private Integer unitAmount;

    @Column
    private LocalDateTime createdAt;

    @Column
    private Double minimumAmount;

    @Column
    private String note;
}
