package ru.practicum.service.compilation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.practicum.service.compilation.model.Compilation;

import java.util.List;

public interface CompilationRepository extends JpaRepository<Compilation, Long> {

    @Query(value = """
        SELECT *
        FROM compilations c
        ORDER BY c.id ASC
        LIMIT :size OFFSET :from
        """, nativeQuery = true)
    List<Compilation> findAll(@Param("from") Long from,
                              @Param("size") Long size);

    @Query(value = """
        SELECT *
        FROM compilations c
        WHERE c.pinned = :pinned
        ORDER BY c.id ASC
        LIMIT :size OFFSET :from
        """, nativeQuery = true)
    List<Compilation> findAllByPinned(@Param("pinned") Boolean pinned,
                                      @Param("from") Long from,
                                      @Param("size") Long size);

}
