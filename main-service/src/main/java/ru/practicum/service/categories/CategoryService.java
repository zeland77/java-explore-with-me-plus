package ru.practicum.service.categories;

import ru.practicum.service.categories.dto.CategoryDto;

import java.util.List;

public interface CategoryService {
    List<CategoryDto> getCategories(Long size, Long from);

    CategoryDto getById(Long catId);

    CategoryDto addNew(CategoryDto categoryDto);

    CategoryDto update(Long catId, CategoryDto categoryDto);

    void delete(Long catId);

}
