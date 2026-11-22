package com.lingosphinx.gamification.repository;

import com.lingosphinx.gamification.domain.GoalProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface GoalProgressRepository extends JpaRepository<GoalProgress, Long>, JpaSpecificationExecutor<GoalProgress> {
    List<GoalProgress> findTop100ByPropagatedAtIsNullOrderByIdAsc();
    List<GoalProgress> findAllByGoalId(Long goalId);
}