package com.dongyoung.mes.production.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "production_plan")
public class ProductionPlanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String createUserName;

    @Column
    private Integer defYear;

    @Column
    private Integer defMonth;

    @Column
    private String planTitle;

    @Column
    private LocalDateTime createdAt;
}
