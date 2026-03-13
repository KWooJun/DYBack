package com.dongyoung.mes.energy;

import com.dongyoung.mes.energy.dto.AiRes;
import com.dongyoung.mes.energy.dto.FacilityRes;
import com.dongyoung.mes.energy.dto.PeriodRes;
import com.dongyoung.mes.energy.dto.TotalRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EnergyMapper {

    // 종합 전력 조회
    List<TotalRes> getTotalList();

    // 기간별 전력 조회
    List<PeriodRes> getPeriodList();

    // 설비별 전력 조회
    List<FacilityRes> getFacilityList();

    // AI 전력 조회
    List<AiRes> getAiList();
}
