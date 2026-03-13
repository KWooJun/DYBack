package com.dongyoung.mes.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "`system_group`")
@Entity
public class GroupEntity {

    // 그룹 Entity

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "group_name")
    private String groupName;

    @Column(name = "is_used", columnDefinition = "TINYINT")
    private Boolean isUsed;

    @Column(name = "create_at")
    private LocalDateTime createAt;

}
