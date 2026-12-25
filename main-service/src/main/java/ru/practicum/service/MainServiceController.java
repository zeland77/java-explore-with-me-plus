package ru.practicum.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.practicum.client.StatsClient;
import ru.practicum.dto.EndpointHitDto;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@RestController
@RequiredArgsConstructor
public class MainServiceController {
    private final StatsClient statsClient;

    private final AtomicLong idGenerator = new AtomicLong(1);

    @PostMapping("/admin/users")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> addUser() {
        return Map.of("id", idGenerator.getAndIncrement());
    }

    @PostMapping("/admin/categories")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> addCategory() {
        return Map.of("id", idGenerator.getAndIncrement());
    }

    @PostMapping("/users/{userId}/events")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> addEvent() {
        return Map.of("id", idGenerator.getAndIncrement());
    }

    @PatchMapping("/admin/events/{eventId}")
    public Map<String, Object> publishEvent(@PathVariable Long eventId) {
        return Map.of("id", eventId);
    }

    @GetMapping("/events")
    public void getEvents(HttpServletRequest request) {
        log.info("GET /events");
        statsClient.hit(EndpointHitDto.builder()
                .app("ewm-main-service")
                .uri(request.getRequestURI())
                .ip(request.getRemoteAddr())
                .timestamp(LocalDateTime.now())
                .build());
    }

    @GetMapping("/events/{id}")
    public void getEventById(@Valid @PathVariable("id") Long id, HttpServletRequest request) {
        log.info("GET /events: id={}", id);
        statsClient.hit(EndpointHitDto.builder()
                .app("ewm-main-service")
                .uri(request.getRequestURI()) // вернёт "/events/45"
                .ip(request.getRemoteAddr())
                .timestamp(LocalDateTime.now())
                .build());
    }

}
