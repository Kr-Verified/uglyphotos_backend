package com.uglyphotos.adapter.in.web.dto.response;

import com.uglyphotos.domain.category.Category;

import java.time.Instant;
import java.util.UUID;

public record CategoryResponse(
        UUID id,
        String name,
        String description,
        String contentType,
        String sensitivity,
        String status,
        Instant createdAt,
        Instant updatedAt
) {
    public static CategoryResponse from(Category category) {
        return new CategoryResponse(
                category.id(),
                category.name(),
                category.description(),
                category.contentType().name(),
                category.sensitivity().name(),
                category.status().name(),
                category.createdAt(),
                category.updatedAt()
        );
    }
}
