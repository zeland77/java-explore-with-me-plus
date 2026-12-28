package ru.practicum.service.event.dto;

import lombok.Data;
import ru.practicum.service.categories.dto.CategoryDto;
import ru.practicum.service.user.dto.UserShortDto;

@Data
public class EventShortDto {

    private String annotation;

    private CategoryDto category;

    private Long confirmedRequests;

    private String eventDate;

    private Long id;

    private UserShortDto initiator;

    private Boolean paid;

    private String title;

    private Long views;

}
