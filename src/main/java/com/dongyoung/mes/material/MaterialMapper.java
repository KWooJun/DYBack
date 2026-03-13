package com.dongyoung.mes.material;

import com.dongyoung.mes.material.adjustment.dto.AdjustmentDetailRes;
import com.dongyoung.mes.material.adjustment.dto.AdjustmentRes;
import com.dongyoung.mes.material.paymentManagement.dto.PMRes;
import com.dongyoung.mes.material.receiptIssue.dto.ReceiptIssueRes;
import com.dongyoung.mes.material.stockManagement.dto.ItemName;
import com.dongyoung.mes.material.stockManagement.dto.SMRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MaterialMapper {

    // 입고/출고 조회
    List<ReceiptIssueRes> getInOutList();

    // 수불관리 조회
    List<SMRes> getStockManageList();

    // 재고 구분에 맞게 품명 가져오기
    List<ItemName> getItemName(String stockCategory);

    // 재고관리 조회
    List<PMRes> getPaymentManagementList();

    // 재고조정 재고 목록 조회
    List<AdjustmentRes> getMaterialList();

    // 재고조정 이력 조회
    List<AdjustmentDetailRes> getAdjustList(Integer stockItemId);
}
