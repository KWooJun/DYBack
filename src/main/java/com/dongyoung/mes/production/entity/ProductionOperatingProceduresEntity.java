package com.dongyoung.mes.production.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "production_operating_procedures")
public class ProductionOperatingProceduresEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String sopCode;

    @Column
    private String sopName;

    @Column
    private String version;

    @Column
    private LocalDate createdAt;

    @Column(columnDefinition = "TINYINT(2)")
    private Boolean isUsed;

    @Column
    private String note;
}
