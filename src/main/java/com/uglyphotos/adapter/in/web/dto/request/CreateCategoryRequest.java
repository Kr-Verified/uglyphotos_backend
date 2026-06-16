package com.uglyphotos.adapter.in.web.dto.request;

import com.uglyphotos.domain.category.CategorySensitivity;
import com.uglyphotos.domain.category.ContentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateCategoryRequest(
        @NotBlank String name,
        String description,
        @NotNull ContentType contentType,
        @NotNull CategorySensitivity sensitivity
) {
}
