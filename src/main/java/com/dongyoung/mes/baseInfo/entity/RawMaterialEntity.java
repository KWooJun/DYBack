package com.dongyoung.mes.baseInfo.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "info_raw_material")
public class RawMaterialEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer contractorId;

    @Column
    private String category;

    @Column
    private String materialsName;

    @Column
    private Double width;

    @Column
    private Double depth;

    @Column
    private Double height;

    @Column
    private String unit;

    @Column
    private LocalDateTime createdAt;

    @Column
    private String note;

    @Column(columnDefinition = "TINYINT(1)")
    private Boolean isDelete;
}
