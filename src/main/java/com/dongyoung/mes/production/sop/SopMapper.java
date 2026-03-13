package com.dongyoung.mes.production.sop;

import com.dongyoung.mes.production.sop.dto.SopRes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SopMapper {
    List<SopRes> getSopList();
}
