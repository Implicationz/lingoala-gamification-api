package com.lingosphinx.gamification.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Entity
@SuperBuilder
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GoalProgress extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "goal_id")
    private Goal goal;

    private ProgressValue value;

    @Builder.Default
    private Instant startedAt = Instant.EPOCH;
    @Builder.Default
    private Instant finishedAt = Instant.now();
    // Null until the scheduled scan has applied this progress to its goal and propagated it.
    @Builder.Default
    private Instant propagatedAt = null;

    public static GoalProgress of(Goal goal, ProgressValue value) {
        return GoalProgress.builder()
                .goal(goal)
                .value(value)
                .build();
    }
}
