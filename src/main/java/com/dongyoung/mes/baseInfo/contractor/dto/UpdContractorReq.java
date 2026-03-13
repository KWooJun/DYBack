package com.dongyoung.mes.baseInfo.contractor.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdContractorReq {
    private Integer id;
    private String category;
    private String code;
    private String contractorName;
    private String bossName;
    private String phone;
    private String fax;
    private String address;
    private String categoryBusiness;
    private String note;
}
