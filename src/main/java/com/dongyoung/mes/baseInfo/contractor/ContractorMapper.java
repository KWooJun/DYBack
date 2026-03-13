package com.dongyoung.mes.baseInfo.contractor;

import com.dongyoung.mes.baseInfo.contractor.dto.InsContractorReq;
import com.dongyoung.mes.baseInfo.contractor.dto.SelContractorRes;
import com.dongyoung.mes.baseInfo.contractor.dto.UpdContractorReq;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ContractorMapper {
    int InsContractor(InsContractorReq req);
    int UpdContractor(UpdContractorReq req);
    List<SelContractorRes> SelContractor();
    int DelContractor(int id);
}
