package com.dongyoung.mes.production.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "production_operating_procedures_file")
public class ProductionOperatingProceduresFileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer proceduresId;

    @Column
    private String fileName;

    @Column
    private String fileAddress;

    @Column
    private String fileSize;

    @Column
    private LocalDateTime createdAt;

    @Column(columnDefinition = "TINYINT(2)")
    private Boolean isUsed;
}
