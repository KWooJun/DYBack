package com.dongyoung.mes.production.productionPlanDetail;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.production.entity.ProductionPlanDetailEntity;
import com.dongyoung.mes.production.entity.ProductionPlanDetailFile;
import com.dongyoung.mes.production.productionPlanDetail.dto.ProductionPlanDetailReq;
import com.dongyoung.mes.production.productionPlanDetail.dto.SelProductionDetailRes;
import com.dongyoung.mes.production.productionPlanDetail.dto.SelProducts;
import com.dongyoung.mes.production.productionPlanDetailFile.ProductionPlanDetailFileService;
import com.dongyoung.mes.production.repository.ProductionPlanDetailFileRepository;
import com.dongyoung.mes.production.repository.ProductionPlanDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductionPlanDetailService {
    private final ProductionPlanDetailRepository productionPlanDetailRepository;
    private final ProductionPlanDetailFileRepository productionPlanDetailFileRepository;
    private final ProductionPlanDetailFileService productionPlanDetailFileService;
    private final ProductionPlanDetailMapper productionPlanDetailMapper;
    private final AuthorizationChecker authorizationChecker;

    private String generatePlanSerialNumber() {
        // 오늘 날짜로 prefix 생성: P260305
        String datePrefix = "P" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyMMdd"));

        // 오늘 날짜로 시작하는 가장 큰 시리얼 번호 조회
        String maxSerial = productionPlanDetailRepository.findMaxSerialNumberByPrefix(datePrefix);

        int nextSeq = 1;
        if (maxSerial != null) {
            // "P260305-03" → "03" → 3 → 4
            String seqStr = maxSerial.substring(maxSerial.lastIndexOf("-") + 1);
            nextSeq = Integer.parseInt(seqStr) + 1;
        }

        // P260305-01 형식으로 반환
        return String.format("%s-%02d", datePrefix, nextSeq);
    }

    public void upsertProductionPlanDetail(ProductionPlanDetailReq req){
        if(req.getId() == null){
            boolean isRole = authorizationChecker.hasPermission(5, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("생산계획를 등록할 권한이 없습니다.");
            }
            ProductionPlanDetailEntity entity = new ProductionPlanDetailEntity();
            entity.setProductionPlanId(req.getProductionPlanId());
            entity.setContractorId(req.getContractorId());
            entity.setProductsId(req.getProductsId());
            entity.setUserId(req.getUserId());
            entity.setPlanAmount(req.getPlanAmount());
            entity.setWidth(req.getWidth());
            entity.setHeight(req.getHeight());
            entity.setDepth(req.getDepth());
            entity.setCreatedAt(LocalDateTime.now());
            entity.setNote(req.getNote());

            entity.setPlanSerialNumber(generatePlanSerialNumber());

            productionPlanDetailRepository.saveAndFlush(entity);


        } else {
            boolean isRole = authorizationChecker.hasPermission(5, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("생산계획를 수정할 권한이 없습니다.");
            }
            ProductionPlanDetailEntity entity = productionPlanDetailRepository.findById(req.getId()).orElseThrow();
            entity.setProductionPlanId(req.getProductionPlanId());
            entity.setContractorId(req.getContractorId());
            entity.setProductsId(req.getProductsId());
            entity.setUserId(req.getUserId());
            entity.setPlanAmount(req.getPlanAmount());
            entity.setWidth(req.getWidth());
            entity.setHeight(req.getHeight());
            entity.setDepth(req.getDepth());
            entity.setNote(req.getNote());

            productionPlanDetailRepository.saveAndFlush(entity);

        }
    }

    @Transactional
    public void delete(Integer id){
        boolean isRole = authorizationChecker.hasPermission(5, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("생산계획를 삭제할 권한이 없습니다.");
        }
        List<ProductionPlanDetailFile> files = productionPlanDetailFileRepository.findByProductionPlanDetailId(id);
        for(ProductionPlanDetailFile file : files){
            productionPlanDetailFileService.deleteFile(file.getId());
        }
        productionPlanDetailRepository.deleteById(id);
    }

    @Transactional
    public List<SelProductionDetailRes> getProductionPlanDetailList(Integer productionPlanId){
        boolean isRole = authorizationChecker.hasPermission(5, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("생산계획를 조회할 권한이 없습니다.");
        }
        return productionPlanDetailMapper.SelProductionDetail(productionPlanId);
    }

    public List<SelProducts> SelProducts(){
        return productionPlanDetailMapper.SelProducts();
    }
}
