package com.uglyphotos.domain.post;

import com.uglyphotos.domain.category.Category;
import com.uglyphotos.domain.category.CategorySensitivity;
import com.uglyphotos.domain.category.ContentType;
import com.uglyphotos.domain.common.DomainException;

import java.time.Instant;
import java.util.UUID;

public record Post(
        UUID id,
        UUID authorId,
        UUID categoryId,
        UUID originGroupId,
        String title,
        String content,
        String description,
        String imageUrl,
        String thumbnailUrl,
        PostStatus status,
        boolean consentChecked,
        boolean sensitiveConsentChecked,
        Instant createdAt,
        Instant updatedAt
) {

    public Post {
        if (authorId == null || categoryId == null || originGroupId == null) {
            throw new DomainException("POST_TARGET_REQUIRED", "Post author, category and group are required.");
        }
        if (title == null || title.isBlank()) {
            throw new DomainException("POST_TITLE_REQUIRED", "Post title is required.");
        }
        if (!consentChecked) {
            throw new DomainException("POST_CONSENT_REQUIRED", "Post consent is required.");
        }
    }

    public static Post create(
            UUID authorId,
            Category category,
            UUID originGroupId,
            String title,
            String content,
            String description,
            String imageUrl,
            String thumbnailUrl,
            boolean consentChecked,
            boolean sensitiveConsentChecked,
            Instant now
    ) {
        validateContent(category, content, imageUrl, sensitiveConsentChecked);
        return new Post(
                UUID.randomUUID(),
                authorId,
                category.id(),
                originGroupId,
                title.trim(),
                blankToNull(content),
                blankToNull(description),
                blankToNull(imageUrl),
                blankToNull(thumbnailUrl),
                PostStatus.ACTIVE,
                consentChecked,
                sensitiveConsentChecked,
                now,
                now
        );
    }

    private static void validateContent(Category category, String content, String imageUrl, boolean sensitiveConsentChecked) {
        if (category.sensitivity() == CategorySensitivity.SENSITIVE && !sensitiveConsentChecked) {
            throw new DomainException("POST_SENSITIVE_CONSENT_REQUIRED", "Sensitive category consent is required.");
        }
        if ((category.contentType() == ContentType.TEXT || category.contentType() == ContentType.IMAGE_TEXT)
                && (content == null || content.isBlank())) {
            throw new DomainException("POST_CONTENT_REQUIRED", "Text content is required.");
        }
        if ((category.contentType() == ContentType.IMAGE || category.contentType() == ContentType.IMAGE_TEXT)
                && (imageUrl == null || imageUrl.isBlank())) {
            throw new DomainException("POST_IMAGE_REQUIRED", "Image URL is required.");
        }
    }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
