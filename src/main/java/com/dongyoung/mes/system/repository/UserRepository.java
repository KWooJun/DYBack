package com.dongyoung.mes.system.repository;

import com.dongyoung.mes.system.entity.UserEntity;
import com.dongyoung.mes.system.user_add.dto.UserInfoDTO;
import com.dongyoung.mes.system.user_add.dto.UserListDTO;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {


    @EntityGraph(attributePaths = "group")
    Optional<UserEntity> findWithGroupById(Integer id);

    Optional<UserEntity> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("""
            SELECT new com.dongyoung.mes.system.user_add.dto.UserListDTO(
                u.id,
                u.email,
                u.userName,
                u.socialSecurityNumber,
                u.phone,
                u.hireDate,
                dept.categoryName,
                pos.categoryName,
                g.groupName,
                u.isUsed
            )
            FROM UserEntity u
            LEFT JOIN u.department dept
            LEFT JOIN u.position pos
            LEFT JOIN u.group g
            WHERE u.isHidden = false
            ORDER BY g.id ASC, u.id ASC
            """)
    List<UserListDTO> findAllVisibleUsers();


    @Query("SELECT new com.dongyoung.mes.system.user_add.dto.UserInfoDTO(" +
            "u.id, " +
            "u.department.id, u.group.id, u.position.id, " +
            "u.userName, u.email, u.socialSecurityNumber, u.phone, u.hireDate, " +
            "u.address, u.isUsed) " +
            "FROM UserEntity u " +
            "WHERE u.id = :id AND u.isHidden = false")
    Optional<UserInfoDTO> findUserInfoById(@Param("id") Integer id);

    long countByGroup_Id(Integer id);
}
