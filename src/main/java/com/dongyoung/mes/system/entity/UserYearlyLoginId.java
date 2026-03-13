package com.dongyoung.mes.system.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class UserYearlyLoginId implements Serializable {
    private Integer userId;
    private Integer year;
}
