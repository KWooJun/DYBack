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
@Table(name = "system_module_group_role")
@Entity
public class ModuleGroupRoleEntity {

    // 그룹권한 Entity

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private GroupEntity group;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_id")
    private ModuleEntity module;

    @Column(name = "read_role", columnDefinition = "TINYINT")
    private Boolean readRole;

    @Column(name = "create_role", columnDefinition = "TINYINT")
    private Boolean createRole;

    @Column(name = "update_role", columnDefinition = "TINYINT")
    private Boolean updateRole;

    @Column(name = "delete_role", columnDefinition = "TINYINT")
    private Boolean deleteRole;

}
