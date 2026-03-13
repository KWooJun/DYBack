package com.dongyoung.mes.production.productionPlan;


import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.production.entity.ProductionPlanEntity;
import com.dongyoung.mes.production.entity.ProductionPlanFileEntity;
import com.dongyoung.mes.production.productionPlan.dto.ProductionPlanReq;
import com.dongyoung.mes.production.productionPlan.dto.ProductionPlanRes;
import com.dongyoung.mes.production.productionPlanFile.ProductionPlanFileService;
import com.dongyoung.mes.production.repository.ProductionPlanFileRepository;
import com.dongyoung.mes.production.repository.ProductionPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductionPlanService {
    private final ProductionPlanRepository productionPlanRepository;
    private final ProductionPlanFileRepository productionPlanFileRepository;
    private final ProductionPlanFileService productionPlanFileService;
    private final ProductionPlanMapper productionPlanMapper;
    private final AuthorizationChecker authorizationChecker;
    public Integer upsertProductionPlan(ProductionPlanReq req){
        if(req.getId() == null){
            boolean isRole = authorizationChecker.hasPermission(5, AuthorizationChecker.RoleType.CREATE);
            if (!isRole) {
                throw new AccessDeniedException("생산계획를 등록할 권한이 없습니다.");
            }

            ProductionPlanEntity entity = new ProductionPlanEntity();
            entity.setCreateUserName(req.getCreateUserName());
            entity.setDefYear(req.getDefYear());
            entity.setDefMonth(req.getDefMonth());
            entity.setPlanTitle(req.getPlanTitle());
            entity.setCreatedAt(LocalDateTime.now());

            productionPlanRepository.saveAndFlush(entity);

            if(req.getFileIds() != null){
                for(Integer fileId : req.getFileIds()){
                    ProductionPlanFileEntity fileEntity = productionPlanFileRepository.findById(fileId).orElseThrow();
                    fileEntity.setProductionPlanId(entity.getId());
                    productionPlanFileRepository.saveAndFlush(fileEntity);
                }
            }

            return entity.getId();

        } else {
            boolean isRole = authorizationChecker.hasPermission(5, AuthorizationChecker.RoleType.UPDATE);
            if (!isRole) {
                throw new AccessDeniedException("생산계획를 수정할 권한이 없습니다.");
            }

            ProductionPlanEntity entity = productionPlanRepository.findById(req.getId()).orElseThrow();
            entity.setCreateUserName(req.getCreateUserName());
            entity.setDefYear(req.getDefYear());
            entity.setDefMonth(req.getDefMonth());
            entity.setPlanTitle(req.getPlanTitle());

            productionPlanRepository.saveAndFlush(entity);

            List<Integer> keepFileIds = req.getKeepFileIds() != null ? req.getKeepFileIds() : List.of();
            List<ProductionPlanFileEntity> existingFiles = productionPlanFileRepository.findByProductionPlanId(entity.getId());

            for(ProductionPlanFileEntity existingFile : existingFiles){
                if(!keepFileIds.contains(existingFile.getId())){
                    productionPlanFileRepository.deleteById(existingFile.getId());
                }
            }
            if(req.getFileIds() != null){
                for(Integer fileId : req.getFileIds()){
                    ProductionPlanFileEntity fileEntity = productionPlanFileRepository.findById(fileId).orElseThrow();
                    fileEntity.setProductionPlanId(entity.getId());
                    productionPlanFileRepository.saveAndFlush(fileEntity);
                }
            }

            return entity.getId();
        }
    }

    @Transactional
    public void delete(Integer id){
        boolean isRole = authorizationChecker.hasPermission(5, AuthorizationChecker.RoleType.DELETE);
        if (!isRole) {
            throw new AccessDeniedException("생산계획를 삭제할 권한이 없습니다.");
        }

        List<ProductionPlanFileEntity> files = productionPlanFileRepository.findByProductionPlanId(id);
        for(ProductionPlanFileEntity file : files){
            productionPlanFileService.deleteFile(file.getId());
        }
        productionPlanRepository.deleteById(id);
    }

    @Transactional
    public List<ProductionPlanRes> getProductionPlanList(){
        boolean isRole = authorizationChecker.hasPermission(5, AuthorizationChecker.RoleType.READ);
        if (!isRole) {
            throw new AccessDeniedException("생산계획를 조회할 권한이 없습니다.");
        }

        List<ProductionPlanRes> list = productionPlanMapper.SelProductionPlan();
        for(ProductionPlanRes res : list){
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

        return list;
    }
}
