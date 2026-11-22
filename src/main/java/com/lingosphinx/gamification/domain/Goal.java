package com.lingosphinx.gamification.domain;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.BatchSize;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@SuperBuilder
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(
        uniqueConstraints = @UniqueConstraint(columnNames = {"definition_id", "contestant_id"}),
        indexes = {
                @Index(name = "idx_goal_contestant_id", columnList = "contestant_id")
        }
)
public class Goal extends BaseEntity {

    @ManyToOne(optional = false)
    private GoalDefinition definition;

    @ManyToOne(optional = false)
    private Contestant contestant;

    @Builder.Default
    private ProgressValue progress = ProgressValue.valueOf(0);

    @Builder.Default
    private Instant lastProgress = Instant.EPOCH;

    @Builder.Default
    @BatchSize(size = 20)
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Objective> objectives = new ArrayList<>();

    public static Goal fromDefinition(GoalDefinition definition, Contestant contestant) {
        return Goal.builder()
                .definition(definition)
                .contestant(contestant)
                .progress(ProgressValue.ZERO)
                .lastProgress(Instant.EPOCH)
                .objectives(new ArrayList<>())
                .build();
    }

    public void reset() {
        setProgress(ProgressValue.ZERO);
    }

    public double getPercentage() {
        if (definition.getTarget() != null && definition.getTarget().getValue() != 0) {
            return (progress.getValue() / (double) definition.getTarget().getValue()) * 100;
        }
        return 0;
    }

    public GoalType getType() {
        return definition.getType();
    }

    public String getName() {
        return definition.getName();
    }

    public String getReference() {
        return definition.getReference();
    }

    public GoalZone getZone() {
        return definition.getZone();
    }

    public ProgressValue getTarget() {
        return definition.getTarget();
    }

    public void setTarget(ProgressValue value) {
        definition.setTarget(value);
    }

    public long resting() {
        return definition.getTarget().getValue() - progress.getValue();
    }

    public boolean isComplete() {
        return resting() <= 0;
    }


    public void apply(GoalProgress goalProgress) {
        if(!this.canApply(goalProgress)) {
            return;
        }
        this.progress = goalProgress.getValue();
        this.lastProgress = Instant.now();
    }

    public String getImage() {
        return definition.getImage();
    }

    public boolean canApply(GoalProgress goalProgress) {
        return goalProgress.getValue().isGreater(this.progress);
    }

    public void recalculateProgress() {
        this.progress = this.objectives.stream().reduce(ProgressValue.ZERO, (acc, objective) -> acc.add(objective.progressValue()), ProgressValue::add);
        this.lastProgress = Instant.now();
    }
}