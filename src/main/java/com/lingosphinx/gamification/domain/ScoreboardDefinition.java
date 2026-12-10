package com.lingosphinx.gamification.domain;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(name = "uq_scoreboard_definition_goal_zone",
        columnNames = {"goal_zone_id"}))
@SuperBuilder
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ScoreboardDefinition extends BaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "goal_zone_id", nullable = false)
    private GoalZone goalZone;

    @Builder.Default
    @OneToMany(mappedBy = "scoreboardDefinition")
    private List<ScoreDefinition> scoreDefinitions = new ArrayList<>();
}
