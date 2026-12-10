package com.lingosphinx.gamification.domain;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "scoreboard", uniqueConstraints = @UniqueConstraint(name = "uq_scoreboard_definition_contestant",
        columnNames = {"definition_id", "contestant_id"}))
@SuperBuilder
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Scoreboard extends BaseEntity {

    @ManyToOne(optional = false)
    private Contestant contestant;

    @ManyToOne(optional = false)
    @JoinColumn(name = "definition_id")
    private ScoreboardDefinition definition;

    @Builder.Default
    @OneToMany(mappedBy = "scoreboard", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Score> scores = new ArrayList<>();
}
