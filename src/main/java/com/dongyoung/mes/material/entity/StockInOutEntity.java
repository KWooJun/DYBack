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
@Table(name = "stock_inout")
public class StockInOutEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer stockItemId;

    @Column
    private String userName;

    @Column
    private String stockInOut;

    @Column
    private LocalDateTime inoutDate;

    @Column
    private String spec;

    @Column
    private Double quantity;

    @Column
    private Integer unitAmount;

    @Column
    private String note;

    @Column
    private LocalDateTime createdAt;

    @Column
    private String lotNumber;
}
