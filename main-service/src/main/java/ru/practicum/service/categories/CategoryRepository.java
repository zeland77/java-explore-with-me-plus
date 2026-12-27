package ru.practicum.service.categories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.practicum.service.categories.model.Category;
import ru.practicum.service.user.model.User;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query(value = """
        SELECT *
        FROM categories c
        ORDER BY c.id ASC
        LIMIT :size OFFSET :from
        """, nativeQuery = true)
    List<Category> findAll(@Param("from") Long from,
                       @Param("size") Long size);
}
