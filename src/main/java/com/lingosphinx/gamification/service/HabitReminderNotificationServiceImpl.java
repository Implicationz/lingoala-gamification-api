package com.lingosphinx.gamification.service;

import com.lingoala.notification.dto.NotificationDto;
import com.lingoala.notification.dto.NotificationIntentDto;
import com.lingoala.notification.dto.ReceiverDto;
import com.lingosphinx.gamification.client.NotificationClient;
import com.lingosphinx.gamification.client.NotificationIntentClient;
import com.lingosphinx.gamification.domain.HabitReminder;
import com.lingosphinx.gamification.repository.HabitReminderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class HabitReminderNotificationServiceImpl implements HabitReminderNotificationService {

    private final HabitReminderRepository habitReminderRepository;
    private final NotificationClient notificationClient;
    private final NotificationIntentClient notificationIntentClient;
    private volatile NotificationIntentDto remindersIntent;

    protected NotificationIntentDto getRemindersIntent() {
        if (remindersIntent == null) {
            remindersIntent = notificationIntentClient.create(
                    NotificationIntentDto.builder().key("reminders").build());
        }
        return remindersIntent;
    }

    protected NotificationDto toNotification(HabitReminder habitReminder) {
        var habit = habitReminder.getHabit();
        var name = habit.getDefinition().getName();
        var zone = habit.getDefinition().getZone();
        var message = String.format("Reminder for habit: %s (%s)", name, zone.getName());
        return NotificationDto.builder()
                .intent(getRemindersIntent())
                .title("Habit Reminder")
                .message(message)
                .receiver(ReceiverDto.builder().userId(habit.getContestant().getUserId()).build())
                .build();
    }

    public void processReminder(HabitReminder reminder) {
        try {
            var notification = toNotification(reminder);
            notificationClient.create(notification);
            reminder.setSent(true);
            reminder.setSentAt(Instant.now());
        } catch (Exception ex) {
            log.warn("Reminder could not be sent: {}", reminder.getId(), ex);
        } finally {
            reminder.setTrialCount(reminder.getTrialCount() + 1);
            habitReminderRepository.save(reminder);
        }
    }

    @Transactional
    @Override
    public boolean sendPendingReminders(int batchSize) {
        var maxTrialCount = 3;
        var batch = habitReminderRepository.findLockUnsentReminders(maxTrialCount, batchSize);
        for (var reminder : batch) {
            processReminder(reminder);
        }
        return !batch.isEmpty();
    }

    @Override
    public void sendAllPendingReminders() {
        var batchSize = 20;
        while (this.sendPendingReminders(batchSize));
    }

}