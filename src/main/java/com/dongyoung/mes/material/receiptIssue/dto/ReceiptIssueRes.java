package com.dongyoung.mes.material.receiptIssue.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReceiptIssueRes {
    private Integer id;
    private Integer stockItemId;
    private String inoutDate;
    private String stockInOut;
    private String lotNumber;
    private String itemName;
    private String spec;
    private String unit;
    private Double quantity;
    private String stockUnit;
    private Integer unitAmount;
    private String userName;
    private String note;
}
