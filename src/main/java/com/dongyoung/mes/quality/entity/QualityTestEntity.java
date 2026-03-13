package com.dongyoung.mes.quality.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "quality_test")
public class QualityTestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer contractorId;

    @Column
    private Integer productionPlanDetailId;

    @Column
    private String testSerialNumber;

    @Column
    private LocalDate analysisDate;

    @Column
    private Double inspectionTemperature;

    @Column
    private Double inspectionPressure;

    @Column
    private Double inspectionWeight;

    @Column
    private String inspectionVisual;

    @Column
    private String analysisResults;

    @Column
    private String userName;

    @Column
    private LocalDateTime createdAt;

    @Column
    private String testNote;

    @Column
    private String historyNote;

    @Column
    private String defectType;

    @Column
    private String defectReason;

    @Column
    private String analysisNote;
}
