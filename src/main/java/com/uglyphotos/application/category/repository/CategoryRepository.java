package com.uglyphotos.application.category.repository;

import com.uglyphotos.domain.category.Category;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository {

    Category save(Category category);

    List<Category> findAllActive();

    Optional<Category> findById(UUID id);
}
