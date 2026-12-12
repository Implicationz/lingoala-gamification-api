package com.lingosphinx.gamification.client;

import com.lingoala.notification.dto.NotificationIntentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(contextId = "notificationIntentClient", name = "notification-service", url = "${notification.client.url}")
public interface NotificationIntentClient {

    /**
     * Idempotent: returns the existing intent for the key or creates it.
     */
    @PostMapping("/notification-intent")
    NotificationIntentDto create(@RequestBody NotificationIntentDto notificationIntentDto);
}
