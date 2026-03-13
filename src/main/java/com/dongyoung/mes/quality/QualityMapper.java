package com.dongyoung.mes.quality;

import com.dongyoung.mes.quality.defectiveAnalysis.dto.DefectiveRes;
import com.dongyoung.mes.quality.qualityHistory.dto.QualityHistoryRes;
import com.dongyoung.mes.quality.qualityHistory.dto.QualityRes;
import com.dongyoung.mes.quality.qualityInspection.dto.ProductRes;
import com.dongyoung.mes.quality.qualityInspection.dto.QIRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface QualityMapper {

    // 품질검사 조회
    List<QIRes> getQualityInspectionList();

    // 품질이력관리 조회
    List<QualityRes> getQualityList();

    // 품질이력 조회
    List<QualityHistoryRes> getHistoryList(Integer id);

    // 불량분석 조회
    List<DefectiveRes> getDefectiveList();

    // 생산정보 가져오기
    List<ProductRes> getProductInfo();
}
