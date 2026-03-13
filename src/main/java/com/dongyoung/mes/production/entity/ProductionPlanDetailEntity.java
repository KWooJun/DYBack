package com.dongyoung.mes.production.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "production_plan_detail")
public class ProductionPlanDetailEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer productionPlanId;

    @Column
    private Integer contractorId;

    @Column
    private Integer productsId;

    @Column
    private Integer stockItemId;

    @Column
    private Integer userId;

    @Column
    private String planSerialNumber;

    @Column
    private String workSerialNumber;

    @Column
    private String productName;

    @Column
    private Double width;

    @Column
    private Double depth;

    @Column
    private Double height;

    @Column
    private Double planAmount;

    @Column
    private LocalDateTime createdAt;

    @Column
    private String workType;

    @Column
    private LocalDateTime workStartDate;

    @Column
    private LocalDateTime workEndDate;

    @Column
    private Double useAmount;

    @Column
    private String useUnit;

    @Column
    private Double productionAmount;

    @Column
    private String productionUnit;

    @Column
    private String productionStatus;

    @Column
    private String note;

    @Column
    private String lotNumber;
}
