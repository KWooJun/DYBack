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
@Table(name = "system_user_login_history")
@Entity
public class UserLoginHistoryEntity {

    //  로그인이력 Entity

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @Column(name = "login_date")
    private LocalDateTime loginDate;

    @Column(name = "login_ip")
    private String loginIp;

    @Column(name = "success_login", columnDefinition = "TINYINT")
    private Boolean successLogin;

}
