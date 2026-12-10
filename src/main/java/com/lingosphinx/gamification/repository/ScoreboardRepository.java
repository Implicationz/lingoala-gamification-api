package com.lingosphinx.gamification.repository;

import com.lingosphinx.gamification.domain.Contestant;
import com.lingosphinx.gamification.domain.Scoreboard;
import com.lingosphinx.gamification.domain.ScoreboardDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ScoreboardRepository extends JpaRepository<Scoreboard, Long>, JpaSpecificationExecutor<Scoreboard> {
    Optional<Scoreboard> findByContestantAndDefinition(Contestant contestant, ScoreboardDefinition definition);
}
