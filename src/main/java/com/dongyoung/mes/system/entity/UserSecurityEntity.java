package com.dongyoung.mes.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "system_user_system_security")
@Entity
public class UserSecurityEntity {

    // 시스템보안 Entity

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @Column(name = "fail_possible_cycle")
    private Integer failPossibleCycle;

    @Column(name="pw_change_date")
    private LocalDate pwChangeDate;

    @Column(name = "pw_change_cycle")
    private Integer pwChangeCycle;

    @Column(name = "fail_count")
    private Integer failCount;

    @Column(name = "is_used", columnDefinition = "TINYINT")
    private Boolean isUsed;

    @Column(name = "locked_at")
    private LocalDateTime lockedAt;
}
