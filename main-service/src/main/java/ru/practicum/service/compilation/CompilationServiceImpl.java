package ru.practicum.service.compilation;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.practicum.service.compilation.dto.CompilationDto;
import ru.practicum.service.compilation.dto.NewCompilationDto;
import ru.practicum.service.compilation.dto.UpdateCompilationRequest;
import ru.practicum.service.compilation.mapper.CompilationMapper;
import ru.practicum.service.compilation.model.Compilation;
import ru.practicum.service.event.EventRepository;
import ru.practicum.service.event.model.Event;
import ru.practicum.service.exception.NotFoundException;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CompilationServiceImpl implements CompilationService {

    private final CompilationRepository compilationRepository;

    private final EventRepository eventRepository;

    private final CompilationMapper compilationMapper;

    @Override
    @Transactional
    public CompilationDto save(NewCompilationDto newCompilationDto) {
        log.info("Попытка добавить подборку");

        Compilation compilation = new Compilation();
        compilation.setTitle(newCompilationDto.getTitle());
        compilation.setPinned(newCompilationDto.getPinned() != null ? newCompilationDto.getPinned() : false);
        compilation.setEvents(loadEvents(newCompilationDto.getEvents()));

        Compilation createdCompilation = compilationRepository.save(compilation);

        log.info("Добавлена подборка: {}", createdCompilation);
        return compilationMapper.toDto(createdCompilation);
    }

    @Override
    @Transactional
    public void delete(Long compId) {
        log.info("Попытка удалить подборку с id = {}", compId);

        Compilation compilation = findById(compId);
        compilationRepository.delete(compilation);

        log.info("Удалена подборка: {}", compilation);
    }

    @Override
    @Transactional
    public CompilationDto update(Long compId, UpdateCompilationRequest updateCompilationRequest) {
        log.info("Попытка обновить подборку с id = {}", compId);

        Compilation compilation = findById(compId);

        if (updateCompilationRequest.getTitle() != null) {
            compilation.setTitle(updateCompilationRequest.getTitle());
        }
        if (updateCompilationRequest.getPinned() != null) {
            compilation.setPinned(updateCompilationRequest.getPinned());
        }
        if (updateCompilationRequest.getEvents() != null) {
            compilation.setEvents(loadEvents(updateCompilationRequest.getEvents()));
        }

        Compilation updatedCompilation = compilationRepository.save(compilation);

        log.info("Обновлена подборка: {}", updatedCompilation);
        return compilationMapper.toDto(updatedCompilation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompilationDto> getCompilations(Boolean pinned, Long from, Long size) {
        log.info("Попытка получить подборки");

        if (pinned == null) {
            return compilationMapper.toDtoList(compilationRepository.findAll(from, size));
        }
        return compilationMapper.toDtoList(compilationRepository.findAllByPinned(pinned, from, size));
    }

    @Override
    @Transactional(readOnly = true)
    public CompilationDto getById(Long compId) {
        log.info("Попытка получить подборку с id = {}", compId);

        return compilationMapper.toDto(findById(compId));
    }

    private Compilation findById(Long id) {
        return compilationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Подборка с id = " + id + " не найдена"));
    }

    private List<Event> loadEvents(List<Long> eventIds) {
        if (eventIds == null || eventIds.isEmpty()) {
            return new ArrayList<>();
        }
        return eventRepository.findAllById(eventIds);
    }

}
