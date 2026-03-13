package com.dongyoung.mes.material.receiptIssue.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReceiptIssueReq {
    private Integer id;
    private Integer stockItemId;
    private String stockInOut;
    private String inoutDate;
    private String lotNumber;
    private String itemName;
    private String spec;
    private String unit;
    private Double quantity;
    private Integer unitAmount;
    private String note;

    @JsonIgnore
    private String userName;
}
