package ru.practicum.service.categories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.practicum.service.categories.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
