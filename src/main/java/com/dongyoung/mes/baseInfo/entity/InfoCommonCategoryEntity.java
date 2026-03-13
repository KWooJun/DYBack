package com.dongyoung.mes.baseInfo.entity;

import com.dongyoung.mes.system.entity.UserEntity;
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
@Table(name = "info_common_category")
@Entity
public class InfoCommonCategoryEntity {

    // 공통자료 Entity

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private InfoCommonCategoryEntity parent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @Column(name = "category_name")
    private String categoryName;

    @Column(name = "is_used", columnDefinition = "TINYINT")
    private Boolean isUsed;

    @Column(name = "is_delete", columnDefinition = "TINYINT")
    private Boolean isDelete;

    @Column(name = "create_at")
    private LocalDateTime createAt;
}
