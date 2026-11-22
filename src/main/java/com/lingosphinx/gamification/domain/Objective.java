package com.lingosphinx.gamification.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.*;
import org.hibernate.annotations.BatchSize;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Optional;

@Builder
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@BatchSize(size = 30)
@Entity
@Table(
        uniqueConstraints = @UniqueConstraint(columnNames = {"definition_id", "parent_id", "child_id"})
)
public class Objective extends BaseEntity {

    @ManyToOne(optional = false)
    private ObjectiveDefinition definition;

    @ManyToOne(optional = false)
    private Goal parent;

    @ManyToOne(optional = false)
    private Goal child;

    @ManyToOne(optional = true)
    private GoalProgress propagation;

    public static Objective fromDefinition(ObjectiveDefinition definition, Goal parent, Goal child) {
        var objective = Objective.builder()
                .definition(definition)
                .parent(parent)
                .child(child)
                .build();
        return objective;
    }

    public ProgressValue progressValue() {
        var progress = this.child.getProgress();
        return progress.weighted(this.getWorth());
    }

    public GoalProgress propagation() {
        var propagation = GoalProgress.of(this.parent, this.progressValue());
        return propagation;
    }

    public double getWorth() {
        return this.getDefinition().getWorth();
    }
}