package com.dongyoung.mes.facility.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "machine_inspection_management")
public class MachineInspectionManagementEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer machineId;

    @Column
    private String inspectionCategory;

    @Column
    private String inspectionDetail;

    @Column
    private String inspectionResult;

    @Column
    private String specialNote;

    @Column
    private LocalDateTime createdAt;

    @Column
    private LocalDate inspectionAt;

    @Column
    private String userName;
}
