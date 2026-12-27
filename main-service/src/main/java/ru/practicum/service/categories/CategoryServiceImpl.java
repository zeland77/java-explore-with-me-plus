package ru.practicum.service.categories;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.practicum.service.categories.dto.CategoryDto;
import ru.practicum.service.categories.model.Category;
import ru.practicum.service.exception.NotFoundException;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryDto> getCategories(Long size, Long from) {
        List<Category> categories = categoryRepository.findAll(from, size);

        return categoryMapper.toDtoList(categories);
    }

    @Override
    public CategoryDto getById(Long catId) {
        return categoryMapper.toDto(findById(catId));
    }

    @Override
    public CategoryDto addNew(CategoryDto categoryDto) {
        log.info("Попытка добавить категорию");

        Category category = categoryMapper.toEntity(categoryDto);
        Category createdCategory = categoryRepository.save(category);

        log.info("Добавлена категория: {}", createdCategory);
        return categoryMapper.toDto(createdCategory);
    }

    @Override
    public CategoryDto update(Long catId, CategoryDto categoryDto) {
        log.info("Попытка изменить категорию");

        Category categoryToUpdate = findById(catId);
        categoryToUpdate.setName(categoryDto.getName());

        Category updatedCategory = categoryRepository.save(categoryToUpdate);

        log.info("Измененная категория: {}", updatedCategory);
        return categoryMapper.toDto(updatedCategory);
    }

    @Override
    public void delete(Long catId) {
        log.info("Попытка удалить категорию с id = {}", catId);

        Category category = findById(catId);
        categoryRepository.deleteById(catId);

        log.info("Удалена категория: {}", category);
    }

    private Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Пользователь с id = " + id + " не найден"));
    }
}
