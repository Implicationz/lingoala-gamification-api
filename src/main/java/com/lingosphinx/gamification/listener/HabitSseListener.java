package com.lingosphinx.gamification.listener;

import com.lingosphinx.gamification.event.HabitCompletedEvent;
import com.lingosphinx.gamification.event.HabitProgressedEvent;
import com.lingosphinx.gamification.mapper.HabitMapper;
import com.lingosphinx.gamification.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class HabitSseListener {

    public static final String HABIT_PROGRESS_EVENT = "habit-progress";
    public static final String HABIT_COMPLETED_EVENT = "habit-completed";

    private final EventService eventService;
    private final HabitMapper habitMapper;

    @EventListener
    public void onHabitProgressed(HabitProgressedEvent event) {
        eventService.publish(HABIT_PROGRESS_EVENT, habitMapper.toDto(event.getHabit()));
    }

    @EventListener
    public void onHabitCompleted(HabitCompletedEvent event) {
        eventService.publish(HABIT_COMPLETED_EVENT, Map.of("habitId", event.getHabit().getId()));
    }
}
