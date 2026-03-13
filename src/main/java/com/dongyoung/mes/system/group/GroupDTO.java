package com.dongyoung.mes.system.group;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GroupDTO {

    private Integer id;
    private String groupName;
    private Boolean isUsed;

}
