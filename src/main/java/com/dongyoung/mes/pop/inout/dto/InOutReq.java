package com.dongyoung.mes.pop.inout.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InOutReq {
    private Integer id;
    private Integer StockItemId;
    private String stockInOut;
    private String inoutDate;
    private Double quantity;
    private String stockCategory;
    private String lotNumber;
    private String itemName;
    private Double stockAmount;
    private String stockUnit;
    private Integer unitAmount;
    private String note;
    private String spec;

    @JsonIgnore
    private String userName;
}
