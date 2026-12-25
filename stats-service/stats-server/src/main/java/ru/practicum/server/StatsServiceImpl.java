package ru.practicum.server;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.dto.EndpointHitDto;
import ru.practicum.dto.ViewStatsDto;
import ru.practicum.server.exception.ValidationException;
import ru.practicum.server.mapper.HitMapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StatsServiceImpl implements StatsService {
    private final StatsRepository statsRepository;
    private final HitMapper hitMapper;

    @Override
    public List<ViewStatsDto> getStats(LocalDateTime start, LocalDateTime end, List<String> uris, boolean unique) {
        if (start.isAfter(end)) {
            throw new ValidationException("Дата начала диапазона не может быть позже даты окончания");
        }
        boolean hasUris = uris != null && !uris.isEmpty();
        if (unique) {
            return hasUris
                    ? statsRepository.findUniqueStatsByUris(start, end, uris)
                    : statsRepository.findUniqueStats(start, end);
        } else {
            return hasUris
                    ? statsRepository.findAllStatsByUris(start, end, uris)
                    : statsRepository.findAllStats(start, end);
        }
    }

    @Override
    public void saveHit(EndpointHitDto hitDto) {
        statsRepository.save(hitMapper.toEntity(hitDto));
    }

}
