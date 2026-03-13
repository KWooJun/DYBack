package com.dongyoung.mes.facility.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "machine")
public class MachineEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String machineName;

    @Column
    private String spec;

    @Column
    private String processName;

    @Column
    private String purchaseYear;

    @Column
    private Integer amount;

    @Column
    private String unit;

    @Column
    private String installLocation;

    @Column
    private String asCompany;

    @Column
    private String note;

    @Column
    private LocalDateTime createdAt;
}
