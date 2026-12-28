package ru.practicum.service.event;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.practicum.service.event.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}
