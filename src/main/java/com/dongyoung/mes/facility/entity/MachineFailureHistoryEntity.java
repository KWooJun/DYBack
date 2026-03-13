package com.dongyoung.mes.facility.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "machine_failure_history")
public class MachineFailureHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer machineId;

    @Column
    private String failureCategory;

    @Column
    private String failureDetail;

    @Column
    private String failureSolution;

    @Column
    private LocalDateTime failureStart;

    @Column
    private LocalDateTime failureEnd;

    @Column
    private String inactivityTime;

    @Column
    private String userName;

    @Column
    private LocalDateTime createdAt;

    @Column
    private String note;
}
