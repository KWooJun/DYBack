package com.dongyoung.mes.baseInfo.rawMaterials;

import com.dongyoung.mes.baseInfo.rawMaterials.dto.InsRawMaterialsReq;
import com.dongyoung.mes.baseInfo.rawMaterials.dto.SelMaterialName;
import com.dongyoung.mes.baseInfo.rawMaterials.dto.SelRawMaterialsRes;
import com.dongyoung.mes.baseInfo.rawMaterials.dto.UpdRawMaterialsReq;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RawMaterialsMapper {
    int InsRawMaterials(InsRawMaterialsReq req);
    int UpdRawMaterials(UpdRawMaterialsReq req);
    List<SelRawMaterialsRes> SelRawMaterials();
    int DelRawMaterials(int id);
    List<SelMaterialName> SelMaterialName();
}
