package com.lingosphinx.gamification.repository;

import com.lingosphinx.gamification.domain.ScoreboardDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ScoreboardDefinitionRepository extends JpaRepository<ScoreboardDefinition, Long>, JpaSpecificationExecutor<ScoreboardDefinition> {

    Optional<ScoreboardDefinition> findByGoalZone_Id(Long goalZoneId);
}
