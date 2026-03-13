package com.dongyoung.mes.baseInfo.entity;

import com.google.type.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "info_product")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer materialsId;

    @Column
    private Integer commonCategoryId;

    @Column
    private String productName;

    @Column
    private Double width;

    @Column
    private Double depth;

    @Column
    private Double height;

    @Column
    private String unit;

    @Column
    private Double weight;

    @Column
    private LocalDateTime createdAt;

    @Column
    private String note;

    @Column(columnDefinition = "TINYINT(1)")
    private Boolean isDelete;
}
