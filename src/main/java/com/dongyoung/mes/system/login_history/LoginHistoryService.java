package com.dongyoung.mes.system.login_history;

import com.dongyoung.mes.auth.AuthorizationChecker;
import com.dongyoung.mes.system.entity.UserLoginHistoryEntity;
import com.dongyoung.mes.system.entity.UserYearlyLoginCountsView;
import com.dongyoung.mes.system.repository.UserLoginHistoryRepository;
import com.dongyoung.mes.system.repository.UserYearlyLoginCountsRepository;
import com.dongyoung.mes.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoginHistoryService {

    private final UserLoginHistoryRepository userLoginHistoryRepository;
    private final UserYearlyLoginCountsRepository userYearlyLoginCountsRepository;
    private final ModelMapper modelMapper;
    private final AuthorizationChecker authorizationChecker;
    private final SecurityUtil securityUtil;

    /**
     * 📌 전체 조회
     */
    @Transactional(readOnly = true)
    public List<LoginHistoryDTO> getLogin(Integer year) {

        int currentUserId = securityUtil.getCurrentUserId();
        boolean isMaster = authorizationChecker.hasPermission(36, AuthorizationChecker.RoleType.READ);
        int targetYear = (year != null) ? year : LocalDate.now().getYear();

        List<UserYearlyLoginCountsView> entities = isMaster
                ? userYearlyLoginCountsRepository.findById_Year(targetYear)
                : userYearlyLoginCountsRepository.findById_UserIdAndId_Year(currentUserId, targetYear);

        return entities.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }


    /**
     * 📌 한 사람에 대한 상세 조회
     */
    @Transactional(readOnly = true)
    public List<LoginHistoryDetailDTO> getLoginDetail(Integer userId) {
        List<UserLoginHistoryEntity> entities = userLoginHistoryRepository.findByUser_Id(userId);

        return entities.stream()
                .map(entity -> modelMapper.map(entity, LoginHistoryDetailDTO.class))
                .collect(Collectors.toList());
    }

    /*
    * Mapping Method
    */
    private LoginHistoryDTO convertToDto(UserYearlyLoginCountsView entity) {
        return LoginHistoryDTO.builder()
                .userId(entity.getId().getUserId())
                .userName(entity.getUserName())
                .year(entity.getId().getYear())
                .jan(entity.getJan())
                .feb(entity.getFeb())
                .mar(entity.getMar())
                .apr(entity.getApr())
                .may(entity.getMay())
                .jun(entity.getJun())
                .jul(entity.getJul())
                .aug(entity.getAug())
                .sep(entity.getSep())
                .oct(entity.getOct())
                .nov(entity.getNov())
                .decem(entity.getDecem())
                .build();
    }

}
