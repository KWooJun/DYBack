package com.dongyoung.mes.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;

@Getter
@Entity
@Immutable
@Table(name = "v_user_yearly_login_counts")
public class UserYearlyLoginCountsView {

    @EmbeddedId
    private UserYearlyLoginId id;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "jan")
    private BigDecimal jan;

    @Column(name = "feb")
    private BigDecimal feb;

    @Column(name = "mar")
    private BigDecimal mar;

    @Column(name = "apr")
    private BigDecimal apr;

    @Column(name = "may")
    private BigDecimal may;

    @Column(name = "jun")
    private BigDecimal jun;

    @Column(name = "jul")
    private BigDecimal jul;

    @Column(name = "aug")
    private BigDecimal aug;

    @Column(name = "sep")
    private BigDecimal sep;

    @Column(name = "oct")
    private BigDecimal oct;

    @Column(name = "nov")
    private BigDecimal nov;

    @Column(name = "decem")
    private BigDecimal decem;
}
