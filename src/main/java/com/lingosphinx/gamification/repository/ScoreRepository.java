package com.lingosphinx.gamification.repository;

import com.lingosphinx.gamification.domain.Score;
import com.lingosphinx.gamification.domain.ScoreDefinition;
import com.lingosphinx.gamification.domain.Scoreboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ScoreRepository extends JpaRepository<Score, Long>, JpaSpecificationExecutor<Score> {
    Optional<Score> findByDefinitionAndScoreboard(ScoreDefinition definition, Scoreboard scoreboard);
}