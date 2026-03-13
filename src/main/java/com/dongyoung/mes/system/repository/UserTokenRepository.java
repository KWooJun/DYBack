package com.dongyoung.mes.system.repository;

import com.dongyoung.mes.system.entity.UserTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserTokenRepository extends JpaRepository<UserTokenEntity, Integer> {

    Optional<UserTokenEntity> findByUserId(Integer id);

    void deleteByUserId(Integer userId);
}
