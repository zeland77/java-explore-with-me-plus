package ru.practicum.service.compilation;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.practicum.service.compilation.model.Compilation;

public interface CompilationRepository extends JpaRepository<Compilation, Long> {
}
