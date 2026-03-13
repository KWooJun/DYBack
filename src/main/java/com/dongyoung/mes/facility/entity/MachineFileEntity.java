package com.dongyoung.mes.facility.entity;

import com.google.api.client.util.DateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "machine_file")
public class MachineFileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer machineId;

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
