package com.lingosphinx.gamification.service;

import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

public interface EventService {
    SseEmitter subscribe();

    void publish(String eventName, Object data);
}
