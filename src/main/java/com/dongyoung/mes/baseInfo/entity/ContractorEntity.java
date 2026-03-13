package com.dongyoung.mes.baseInfo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "info_contractor")
public class ContractorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String category;

    @Column
    private String code;

    @Column
    private String contractorName;

    @Column
    private String bossName;

    @Column
    private String phone;

    @Column
    private String fax;

    @Column
    private String address;

    @Column
    private String categoryBusiness;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column
    private String note;
}
