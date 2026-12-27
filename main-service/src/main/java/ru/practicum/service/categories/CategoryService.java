package ru.practicum.service.categories;

import ru.practicum.service.categories.dto.CategoryDto;

public interface CategoryService {
    CategoryDto addNew(CategoryDto categoryDto);

    CategoryDto update(Long catId, CategoryDto categoryDto);

    void delete(Long catId);

}
