package com.lingosphinx.gamification.listener;

import com.lingosphinx.gamification.event.ExperienceProgressCreatedEvent;
import com.lingosphinx.gamification.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class ExperienceSseListener {

    public static final String EXPERIENCE_GAINED_EVENT = "experience-gained";

    private final EventService eventService;

    @EventListener
    public void onExperienceProgressCreated(ExperienceProgressCreatedEvent event) {
        var progress = event.getProgress();
        eventService.publish(EXPERIENCE_GAINED_EVENT, Map.of(
                "contestantId", progress.getContestant().getContestant().getId(),
                "zoneId", progress.getContestant().getZone().getId(),
                "experience", progress.getExperience().getValue()
        ));
    }
}
