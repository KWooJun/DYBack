package com.dongyoung.mes.pop.inout.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FindUnitRes {
    private Integer id;
    private String itemName;
    private Double width;
    private Double depth;
    private Double height;
    private String unit;
}
