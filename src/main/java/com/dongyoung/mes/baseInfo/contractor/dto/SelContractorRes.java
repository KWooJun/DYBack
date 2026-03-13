package com.dongyoung.mes.baseInfo.contractor.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SelContractorRes {
    private Integer id;
    private String category;
    private String contractorName;
    private String categoryBusiness;
    private String code;
    private String address;
    private String bossName;
    private String phone;
    private String fax;
    private String createdAt;
    private String note;
}
