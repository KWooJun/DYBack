package com.dongyoung.mes.energy.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "machine_ai_date")
public class machineAiDateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Double cncMachine;

    @Column
    private Double injectionMachine;

    @Column
    private Double r2Data;

    @Column
    private LocalDateTime createdAt;
}
