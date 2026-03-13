package com.dongyoung.mes.system.repository;

import com.dongyoung.mes.system.entity.UserYearlyLoginCountsView;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface UserYearlyLoginCountsRepository extends JpaRepository<UserYearlyLoginCountsView, Integer> {

    List<UserYearlyLoginCountsView> findById_Year(int targetYear);

    List<UserYearlyLoginCountsView> findById_UserIdAndId_Year(int currentUserId, int targetYear);
}
