package com.dongyoung.mes.material.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "stock_adjustment")
public class StockAdjustmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer stockItemId;

    @Column
    private String userName;

    @Column
    private Double changeAmount;

    @Column
    private Double beforeAmount;

    @Column
    private String changeReason;

    @Column
    private String note;

    @Column
    private LocalDateTime createdAt;
}
