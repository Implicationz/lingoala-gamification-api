package com.lingosphinx.gamification.listener;


import com.lingosphinx.gamification.event.GoalProgressCreatedEvent;
import com.lingosphinx.gamification.service.ObjectiveService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class GoalProgressCreatedListener {

    private final ObjectiveService objectiveService;

    @EventListener
    public void onGoalProgressCreated(GoalProgressCreatedEvent event) {
        objectiveService.propagate(event.getProgress());
    }
}

