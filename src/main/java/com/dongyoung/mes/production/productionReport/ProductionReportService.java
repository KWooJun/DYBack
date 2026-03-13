package com.dongyoung.mes.production.productionReport;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.production.entity.ProductionPlanDetailEntity;
import com.dongyoung.mes.production.entity.ProductionPlanDetailFile;
import com.dongyoung.mes.production.productionPlanDetail.ProductionPlanDetailService;
import com.dongyoung.mes.production.productionPlanDetailFile.ProductionPlanDetailFileService;
import com.dongyoung.mes.production.productionReport.dto.*;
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
public class ProductionReportService {
    private final ProductionPlanDetailFileRepository productionPlanDetailFileRepository;
    private final ProductionPlanDetailFileService productionPlanDetailFileService;
    private final ProductionPlanDetailRepository productionPlanDetailRepository;
    private final ProductionReportMapper productionReportMapper;
    private final AuthorizationChecker authorizationChecker;

    private String generatePlanSerialNumber() {
        // 오늘 날짜로 prefix 생성: P260305
        String datePrefix = "W" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyMMdd"));

        // 오늘 날짜로 시작하는 가장 큰 시리얼 번호 조회
        String maxSerial = productionPlanDetailRepository.findMaxWorkSerialNumberByPrefix(datePrefix);

        int nextSeq = 1;
        if (maxSerial != null) {
            // "P260305-03" → "03" → 3 → 4
            String seqStr = maxSerial.substring(maxSerial.lastIndexOf("-") + 1);
            nextSeq = Integer.parseInt(seqStr) + 1;
        }

        // P260305-01 형식으로 반환
        return String.format("%s-%02d", datePrefix, nextSeq);
    }

    public void updateProductionReport(ProductionReportReq req) {
        boolean isRole = authorizationChecker.hasPermission(6, AuthorizationChecker.RoleType.UPDATE);
        if (!isRole) {
            throw new AccessDeniedException("생산일보를 등록할 권한이 없습니다.");
        }
        ProductionPlanDetailEntity entity = productionPlanDetailRepository.findById(req.getId()).orElseThrow();

        entity.setStockItemId(req.getStockItemId());
        entity.setWorkType(req.getWorkType());
        entity.setWorkSerialNumber(generatePlanSerialNumber());
        entity.setWidth(req.getWidth());
        entity.setDepth(req.getDepth());
        entity.setHeight(req.getHeight());
        entity.setLotNumber(req.getLotNumber());
        entity.setWorkStartDate(LocalDateTime.parse(req.getWorkStartDate()));
        entity.setWorkEndDate(LocalDateTime.parse(req.getWorkEndDate()));
        entity.setUseAmount(req.getUseAmount());
        entity.setUseUnit(req.getUseUnit());
        entity.setProductionAmount(req.getProductionAmount());
        entity.setProductionUnit(req.getProductionUnit());
        entity.setNote(req.getNote());
        entity.setProductionStatus(req.getProductionStatus());

        productionPlanDetailRepository.saveAndFlush(entity);

        List<Integer> keepFileIds = req.getKeepFileIds() != null ? req.getKeepFileIds() : List.of();
        List<ProductionPlanDetailFile> existingFiles = productionPlanDetailFileRepository.findByProductionPlanDetailId(entity.getId());

        for (ProductionPlanDetailFile existingFile : existingFiles) {
            if (!keepFileIds.contains(existingFile.getId())) {
                productionPlanDetailFileRepository.deleteById(existingFile.getId());
            }
        }
        if (req.getFileIds() != null) {
            for (Integer fileId : req.getFileIds()) {
                ProductionPlanDetailFile fileEntity = productionPlanDetailFileRepository.findById(fileId).orElseThrow();
                fileEntity.setProductionPlanDetailId(entity.getId());
                productionPlanDetailFileRepository.saveAndFlush(fileEntity);
            }
        }
    }

    @Transactional
    public void delete(Integer id){
        boolean isRole = authorizationChecker.hasPermission(6, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("생산일보를 삭제할 권한이 없습니다.");
        }
        ProductionPlanDetailEntity entity = productionPlanDetailRepository.findById(id).orElseThrow();
        entity.setWorkSerialNumber(null);

        productionPlanDetailRepository.saveAndFlush(entity);

        List<ProductionPlanDetailFile> files = productionPlanDetailFileRepository.findByProductionPlanDetailId(id);
        for(ProductionPlanDetailFile file : files){
            productionPlanDetailFileService.deleteFile(file.getId());
        }
    }

    @Transactional
    public List<ProductionReportRes> getProductionReportList(){
        boolean isRole = authorizationChecker.hasPermission(6, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("생산일보를 조회할 권한이 없습니다.");
        }
        List<ProductionReportRes> lsit = productionReportMapper.SelProductionReport();
        for(ProductionReportRes res : lsit){
            String fileIds = res.getFileIds();
            if(fileIds != null && !fileIds.isBlank()){
                List<Integer> fileIdList = Arrays.stream(fileIds.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .map(Integer::valueOf)
                        .toList();
                res.setFileId(fileIdList);
            } else {
                res.setFileId(Collections.emptyList());
            }

            String fileNames = res.getFileNames();
            if (fileNames != null && !fileNames.isBlank()) {
                List<String> fileNameList = Arrays.stream(fileNames.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .toList();
                res.setFileName(fileNameList);
            } else {
                res.setFileName(Collections.emptyList());
            }
        }

        return lsit;
    }

    public List<SelProductionPlanRes> getProductionPlanList(){
        return productionReportMapper.SelProductionPlan();
    }
    public List<SelCommonCategoryRes> getCommonCategoryList(){
        return productionReportMapper.SelCommonCategory();
    }
    public List<SelStockRes> getStockList(){
        return productionReportMapper.SelStock();
    }
}
