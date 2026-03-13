package com.dongyoung.mes.facility.facilityRegistration.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RegistrationReq {
    private Integer id;
    private String machineName;
    private String spec;
    private String processName;
    private String purchaseYear;
    private Integer amount;
    private String unit;
    private String installLocation;
    private String asCompany;
    private String note;

    private List<Integer> fileIds;
    private List<Integer> keepFileIds;
}
