package com.lingosphinx.gamification.listener;

import com.lingosphinx.gamification.event.GoalCompletedEvent;
import com.lingosphinx.gamification.event.GoalProgressCreatedEvent;
import com.lingosphinx.gamification.mapper.GoalProgressMapper;
import com.lingosphinx.gamification.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class GoalSseListener {

    public static final String GOAL_PROGRESS_EVENT = "goal-progress";
    public static final String GOAL_COMPLETED_EVENT = "goal-completed";

    private final EventService eventService;
    private final GoalProgressMapper goalProgressMapper;

    @EventListener
    public void onGoalProgressCreated(GoalProgressCreatedEvent event) {
        eventService.publish(GOAL_PROGRESS_EVENT, goalProgressMapper.toDto(event.getProgress()));
    }

    @EventListener
    public void onGoalCompleted(GoalCompletedEvent event) {
        eventService.publish(GOAL_COMPLETED_EVENT, Map.of(
                "goalId", event.getGoal().getId(),
                "progressId", event.getProgress().getId()
        ));
    }
}
