package com.dongyoung.mes.system.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SecurityListDTO {

    private Integer id;
    private Integer userId;
    private String userEmail;
    private String userName;
    private Boolean isUsed;
    private Integer failPossibleCycle;
    private Integer pwChangeCycle;
    private LocalDate pwChangeDate;      // String → LocalDate
    private LocalDateTime lockedAt;      // String → LocalDateTime
    private Integer failCount;           // String → Integer
}