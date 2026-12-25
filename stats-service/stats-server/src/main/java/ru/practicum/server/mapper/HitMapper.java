package ru.practicum.server.mapper;

import org.springframework.stereotype.Component;
import ru.practicum.dto.EndpointHitDto;
import ru.practicum.server.model.Hit;

import java.util.Collections;
import java.util.List;

@Component
public class HitMapper {

    public Hit toEntity(EndpointHitDto hitDto) {
        if (hitDto == null) {
            return null;
        }
        return Hit.builder()
                .id(hitDto.getId())
                .app(hitDto.getApp())
                .uri(hitDto.getUri())
                .ip(hitDto.getIp())
                .timestamp(hitDto.getTimestamp())
                .build();
    }

    public EndpointHitDto toDto(Hit hit) {
        if (hit == null) {
            return null;
        }
        return EndpointHitDto.builder()
                .id(hit.getId())
                .app(hit.getApp())
                .uri(hit.getUri())
                .ip(hit.getIp())
                .timestamp(hit.getTimestamp())
                .build();
    }

    public List<EndpointHitDto> toDtoList(List<Hit> hits) {
        if (hits == null || hits.isEmpty()) {
            return Collections.emptyList();
        }
        return hits.stream()
                .map(this::toDto)
                .toList();
    }

}
