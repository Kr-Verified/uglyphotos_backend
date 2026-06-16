package com.uglyphotos.domain.category;

import com.uglyphotos.domain.common.DomainException;

import java.time.Instant;
import java.util.UUID;

public record Category(
        UUID id,
        String name,
        String description,
        ContentType contentType,
        CategorySensitivity sensitivity,
        CategoryStatus status,
        Instant createdAt,
        Instant updatedAt
) {

    public Category {
        if (name == null || name.isBlank()) {
            throw new DomainException("CATEGORY_NAME_REQUIRED", "Category name is required.");
        }
        if (contentType == null) {
            throw new DomainException("CATEGORY_CONTENT_TYPE_REQUIRED", "Category content type is required.");
        }
        if (sensitivity == null) {
            throw new DomainException("CATEGORY_SENSITIVITY_REQUIRED", "Category sensitivity is required.");
        }
    }

    public static Category create(
            String name,
            String description,
            ContentType contentType,
            CategorySensitivity sensitivity,
            Instant now
    ) {
        return new Category(
                UUID.randomUUID(),
                name.trim(),
                description,
                contentType,
                sensitivity,
                CategoryStatus.ACTIVE,
                now,
                now
        );
    }
}
