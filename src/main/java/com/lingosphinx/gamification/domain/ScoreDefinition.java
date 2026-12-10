package com.lingosphinx.gamification.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(name = "uq_score_definition_scoreboard_definition_name",
        columnNames = {"scoreboard_definition_id", "name"}))
@SuperBuilder
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ScoreDefinition extends BaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "scoreboard_definition_id", nullable = false)
    private ScoreboardDefinition scoreboardDefinition;

    private String name = "";

    @ManyToOne
    @JoinColumn(name = "type_id", nullable = false)
    private ScoreType type;

    private String image = "";

    @Builder.Default
    private ExperienceValue experience = ExperienceValue.ZERO;
}