package com.dongyoung.mes.facility;

import com.dongyoung.mes.facility.facilityRegistration.dto.RegistrationRes;
import com.dongyoung.mes.facility.faultHistory.dto.FaultHistoryRes;
import com.dongyoung.mes.facility.inspectionManagement.dto.IMDetailRes;
import com.dongyoung.mes.facility.inspectionManagement.dto.IMRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FacilityMapper {

    // 설비 등록 조회
    List<RegistrationRes> getFacilityList();

    // 점검 관리 설비 조회
    List<IMRes> getMachineList();

    // 점검 관리 조회
    List<IMDetailRes> getInspectionList(Integer machineId);

    // 고장이력/분석 조회
    List<FaultHistoryRes> getFaultList();
}
