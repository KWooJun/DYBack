package com.dongyoung.mes.pop.inout.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetSpecByItemName {
    private Double width;
    private Double depth;
    private Double height;
    private String unit;
    private String spec;
}
