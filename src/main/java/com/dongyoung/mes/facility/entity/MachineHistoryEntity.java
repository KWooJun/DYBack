package com.dongyoung.mes.facility.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "machine_history")
public class MachineHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer machineId;

    @Column
    private Double powerValue;

    @Column
    private Double temperature;

    @Column
    private Double pressure;

    @Column
    private LocalDateTime createdAt;

    @Column
    private String note;
}
