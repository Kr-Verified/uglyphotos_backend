package com.uglyphotos.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreatePostRequest(
        @NotNull UUID categoryId,
        @NotBlank String title,
        String content,
        String description,
        String imageUrl,
        String thumbnailUrl,
        boolean consentChecked,
        boolean sensitiveConsentChecked
) {
}
