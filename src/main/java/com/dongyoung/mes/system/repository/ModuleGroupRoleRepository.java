package com.dongyoung.mes.system.repository;

import com.dongyoung.mes.system.entity.ModuleGroupRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ModuleGroupRoleRepository extends JpaRepository<ModuleGroupRoleEntity, Integer> {
    List<ModuleGroupRoleEntity> findByGroupId(int groupId);

    Optional<ModuleGroupRoleEntity> findByGroupIdAndModuleId(int groupId, int moduleId);

    @Query("SELECT r FROM ModuleGroupRoleEntity r " +
            "JOIN FETCH r.group g " +
            "JOIN FETCH r.module m " +
            "WHERE g.id = :groupId " +
            "ORDER BY m.sortOrder ASC")
    List<ModuleGroupRoleEntity> findWithGroupAndModuleByGroupId(@Param("groupId") Integer groupId);


    Optional<ModuleGroupRoleEntity> findByGroup_IdAndModule_Id(Integer groupId, Integer moduleId);

}
