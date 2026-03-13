package com.dongyoung.mes.system.repository;

import com.dongyoung.mes.system.entity.ModulePersonalRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ModulePersonalRoleRepository extends JpaRepository<ModulePersonalRoleEntity, Integer> {
    List<ModulePersonalRoleEntity> findByUserId(Integer userId);

    @Query("SELECT r FROM ModulePersonalRoleEntity r " +
            "JOIN FETCH r.user u " +
            "JOIN FETCH r.module m " +
            "WHERE u.id = :userId")
    List<ModulePersonalRoleEntity> findWithUserAndModuleByUserId(@Param("userId") Integer userId);

    Optional<ModulePersonalRoleEntity> findByUser_IdAndModule_Id(Integer userId, Integer moduleId);
}
