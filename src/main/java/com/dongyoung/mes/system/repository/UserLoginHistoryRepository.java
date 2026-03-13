package com.dongyoung.mes.system.repository;

import com.dongyoung.mes.system.entity.UserLoginHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface UserLoginHistoryRepository extends JpaRepository<UserLoginHistoryEntity, Integer> {
    List<UserLoginHistoryEntity> findByUser_Id(int userId);
}
