package ru.practicum.service.categories;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import ru.practicum.service.categories.dto.CategoryDto;
import ru.practicum.service.categories.model.Category;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {

    CategoryDto toDto(Category category);

    Category toEntity(CategoryDto categoryDto);

    List<CategoryDto> toDtoList(List<Category> categories);

}