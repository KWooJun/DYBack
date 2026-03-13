package com.dongyoung.mes.material.stockManagement.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SMReq {
    private Integer id;
    private Integer stockItemId;
    private String stockInOut;
    private String inoutDate;
    private String stockCategory;
    private String itemName;
    private String spec;
    private Double quantity;
    private Integer unitAmount;
    private String note;

    @JsonIgnore
    private String userName;
}
