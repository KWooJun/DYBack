package com.dongyoung.mes.system.repository;

import com.dongyoung.mes.system.entity.GroupEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface GroupRepository extends JpaRepository<GroupEntity, Integer> {
    boolean existsByGroupName(String groupName);

    boolean existsByGroupNameAndIdNot(String groupName, Integer id);

    Optional<GroupEntity> findByIdAndIsUsedTrue(Integer id);
}
