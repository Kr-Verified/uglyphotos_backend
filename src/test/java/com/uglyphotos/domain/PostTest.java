package com.uglyphotos.domain;

import com.uglyphotos.domain.category.Category;
import com.uglyphotos.domain.category.CategorySensitivity;
import com.uglyphotos.domain.category.ContentType;
import com.uglyphotos.domain.common.DomainException;
import com.uglyphotos.domain.post.Post;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PostTest {

    @Test
    void textCategoryRequiresContent() {
        Category category = Category.create("한 줄 명언", null, ContentType.TEXT, CategorySensitivity.NORMAL, Instant.now());

        assertThatThrownBy(() -> Post.create(
                UUID.randomUUID(),
                category,
                UUID.randomUUID(),
                "title",
                null,
                null,
                null,
                null,
                true,
                false,
                Instant.now()
        ))
                .isInstanceOf(DomainException.class)
                .hasMessage("Text content is required.");
    }

    @Test
    void sensitiveCategoryRequiresSensitiveConsent() {
        Category category = Category.create("엽사", null, ContentType.IMAGE, CategorySensitivity.SENSITIVE, Instant.now());

        assertThatThrownBy(() -> Post.create(
                UUID.randomUUID(),
                category,
                UUID.randomUUID(),
                "title",
                null,
                null,
                "https://example.com/photo.jpg",
                null,
                true,
                false,
                Instant.now()
        ))
                .isInstanceOf(DomainException.class)
                .hasMessage("Sensitive category consent is required.");
    }
}
