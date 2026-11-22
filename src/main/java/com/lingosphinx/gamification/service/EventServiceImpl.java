package com.lingosphinx.gamification.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Slf4j
@Service
public class EventServiceImpl implements EventService {

    // Subscriptions close after 30 minutes; clients reconnect automatically via EventSource.
    private static final long SUBSCRIPTION_TIMEOUT_MS = 30 * 60 * 1000L;

    private final List<SseEmitter> subscribers = new CopyOnWriteArrayList<>();

    @Override
    public SseEmitter subscribe() {
        var emitter = new SseEmitter(SUBSCRIPTION_TIMEOUT_MS);
        subscribers.add(emitter);
        emitter.onCompletion(() -> subscribers.remove(emitter));
        emitter.onTimeout(() -> subscribers.remove(emitter));
        emitter.onError(e -> subscribers.remove(emitter));
        log.info("SSE subscriber added, count={}", subscribers.size());
        return emitter;
    }

    @Override
    public void publish(String eventName, Object data) {
        var event = SseEmitter.event().name(eventName).data(data);
        for (var emitter : subscribers) {
            try {
                emitter.send(event);
            } catch (IOException | IllegalStateException e) {
                log.debug("Removing SSE subscriber after failed send: {}", e.getMessage());
                subscribers.remove(emitter);
            }
        }
    }
}
