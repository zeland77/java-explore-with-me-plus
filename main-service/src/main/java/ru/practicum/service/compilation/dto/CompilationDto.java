package ru.practicum.service.compilation.dto;

import lombok.Data;
import ru.practicum.service.event.dto.EventShortDto;

import java.util.List;

@Data
public class CompilationDto {

    private Long id;

    private Boolean pinned;

    private String title;

    private List<EventShortDto> events;

}
