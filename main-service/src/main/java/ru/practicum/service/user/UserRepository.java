package ru.practicum.service.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.practicum.service.user.model.User;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query(value = """
            SELECT *
            FROM users u
            ORDER BY u.id ASC
            LIMIT :size OFFSET :from
            """, nativeQuery = true)
    List<User> findAll(@Param("from") Long from,
                       @Param("size") Long size);

    @Query(value = """
            SELECT *
            FROM users u
            WHERE u.id IN (:ids)
            ORDER BY u.id ASC
            LIMIT :size OFFSET :from
            """, nativeQuery = true)
    List<User> findAllByIds(@Param("ids") List<Long> ids,
                            @Param("from") Long from,
                            @Param("size") Long size);
}
