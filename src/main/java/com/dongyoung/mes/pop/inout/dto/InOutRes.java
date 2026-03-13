package com.dongyoung.mes.pop.inout.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InOutRes {
    private Integer id;
    private String StockInOut;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String inoutDate;
    private String itemName;
    private Double width;
    private Double depth;
    private Double height;
    private String unit;
    private Double quantity;
    private String stockUnit;
    private String note;
    private String spec;
    private String userName;
    private Integer unitAmount;
    private String stockCategory;
}
