package com.dongyoung.mes.production.productionReport.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SelStockRes {
    private Integer id;
    private String itemName;
    private Double width;
    private Double depth;
    private Double height;
}
