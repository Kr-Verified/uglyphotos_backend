package com.uglyphotos.adapter.out.persistence;

import com.uglyphotos.application.category.repository.CategoryRepository;
import com.uglyphotos.domain.category.Category;
import com.uglyphotos.domain.category.CategoryStatus;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryCategoryRepository implements CategoryRepository {

    private final Map<UUID, Category> categories = new ConcurrentHashMap<>();

    @Override
    public Category save(Category category) {
        categories.put(category.id(), category);
        return category;
    }

    @Override
    public List<Category> findAllActive() {
        return categories.values().stream()
                .filter(category -> category.status() == CategoryStatus.ACTIVE)
                .sorted(Comparator.comparing(Category::createdAt))
                .toList();
    }

    @Override
    public Optional<Category> findById(UUID id) {
        return Optional.ofNullable(categories.get(id));
    }
}
