package com.lingosphinx.gamification.scheduling;

import com.lingosphinx.gamification.service.GoalProgressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class GoalProgressScheduler {

    private final GoalProgressService goalProgressService;

    @Scheduled(fixedDelay = 1000)
    public void applyPendingProgress() {
        goalProgressService.applyPending();
    }
}
