package com.dongyoung.mes.pop;

import com.dongyoung.mes.pop.failure.dto.FailureRes;
import com.dongyoung.mes.pop.inout.dto.FindUnitRes;
import com.dongyoung.mes.pop.inout.dto.GetSpecByItemName;
import com.dongyoung.mes.pop.inout.dto.InOutRes;
import com.dongyoung.mes.pop.inout.dto.ItemInfoRes;
import com.dongyoung.mes.pop.issue.dto.IssueRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PopMapper {

    // 입/출고 목록 조회
    List<InOutRes> getInOutList();

    // 제품명 & 스펙으로 찾기
    FindUnitRes findItem(String itemName, Double width, Double depth, Double height);

    // 품명에 따라 스펙 보여주기
    public List<GetSpecByItemName> getSpec(String itemName);

    // 재고 정보 가져오기(원자재)
    List<ItemInfoRes> getItemInfo();

    // 재고 정보 가져오기(원자재 제외 모두)
    List<ItemInfoRes> getItemInfo2();

    // 비가동 목록 조회
    List<FailureRes> getFailureList();

    // 이상상태 목록 조회
    List<IssueRes> getIssueList();
}
