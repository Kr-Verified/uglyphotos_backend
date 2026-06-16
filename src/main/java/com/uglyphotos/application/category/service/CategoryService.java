package com.uglyphotos.application.category.service;

import com.uglyphotos.application.category.repository.CategoryRepository;
import com.uglyphotos.domain.category.Category;
import com.uglyphotos.domain.category.CategorySensitivity;
import com.uglyphotos.domain.category.ContentType;
import com.uglyphotos.domain.common.DomainException;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final Clock clock;

    public CategoryService(CategoryRepository categoryRepository, Clock clock) {
        this.categoryRepository = categoryRepository;
        this.clock = clock;
    }

    public Category create(String name, String description, ContentType contentType, CategorySensitivity sensitivity) {
        Category category = Category.create(name, description, contentType, sensitivity, clock.instant());
        return categoryRepository.save(category);
    }

    public List<Category> findAllActive() {
        return categoryRepository.findAllActive();
    }

    public Category get(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new DomainException("CATEGORY_NOT_FOUND", "Category not found."));
    }
}
