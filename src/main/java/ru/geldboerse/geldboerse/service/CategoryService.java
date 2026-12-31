package ru.geldboerse.geldboerse.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.geldboerse.geldboerse.dto.CategoryRequest;
import ru.geldboerse.geldboerse.dto.CategoryResponse;
import ru.geldboerse.geldboerse.entity.Category;
import ru.geldboerse.geldboerse.repository.CategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {
    private final CategoryRepository repository;

    public List<CategoryResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public CategoryResponse getById(Long id) {
        Category category = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("The category was not found"));

        return toResponse(category);
    }

    @Transactional
    public CategoryResponse create(CategoryRequest categoryRequest) {
        boolean exist = repository.existsByNameIgnoreCase(categoryRequest.name());
        if (exist) {
            throw new IllegalArgumentException("A category with that name already exists");
        }

        Category category = new Category();
        category.setName(categoryRequest.name());

        Category savedCategory = repository.save(category);

        return toResponse(savedCategory);
    }

    @Transactional
    public CategoryResponse update(Long id, CategoryRequest categoryRequest) {
        Category category = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("The category was not found"));

        boolean exist = repository.existsByNameIgnoreCase(categoryRequest.name());
        if (exist) {
            throw new IllegalArgumentException("A category with that name already exists");
        }

        category.setName(categoryRequest.name());

        return toResponse(category);
    }

    @Transactional
    public void delete(Long id) {
       boolean exist = repository.existsById(id);

       if (!exist) {
           throw new EntityNotFoundException("The category with such an ID does not exist.");
       }

        repository.deleteById(id);
    }

    private CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName());
    }
}
