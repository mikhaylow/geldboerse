package ru.geldboerse.geldboerse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.geldboerse.geldboerse.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByNameIgnoreCase(String name);
    Category findByName(String name);
}
