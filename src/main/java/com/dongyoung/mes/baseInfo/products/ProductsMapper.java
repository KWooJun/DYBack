package com.dongyoung.mes.baseInfo.products;

import com.dongyoung.mes.baseInfo.products.dto.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductsMapper {
    int InsProducts(InsProductReq req);
    int UpdProducts(UpdProductReq req);
    List<SelProductReq> SelProducts();
    int DelProducts(int id);
    List<SelCategoryName> SelCategoryName();
    List<SelMaterialsName> SelMaterialsName();
}
