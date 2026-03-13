package com.dongyoung.mes.system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "system_module")
@Entity
public class ModuleEntity {

    // 모듈 Entity

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "module_name", nullable = false)
    private String moduleName;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;
}
