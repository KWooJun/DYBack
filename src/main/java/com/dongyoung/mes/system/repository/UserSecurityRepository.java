package com.dongyoung.mes.system.repository;

import com.dongyoung.mes.system.entity.UserSecurityEntity;
import com.dongyoung.mes.system.security.SecurityListDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserSecurityRepository extends JpaRepository<UserSecurityEntity, Integer> {

    Optional<UserSecurityEntity> findByUser_Id(Integer id);

    Optional<UserSecurityEntity> findByUserId(Integer id);

    @Query("SELECT new com.dongyoung.mes.system.security.SecurityListDTO(" +
            "sec.id, u.id, u.email, u.userName, sec.isUsed, " +
            "sec.failPossibleCycle, sec.pwChangeCycle, sec.pwChangeDate, sec.lockedAt, sec.failCount) " +
            "FROM UserEntity u " +
            "LEFT JOIN UserSecurityEntity sec ON sec.user.id = u.id " +
            "WHERE u.isUsed = true")
    List<SecurityListDTO> findAllWithSecurity();

}
