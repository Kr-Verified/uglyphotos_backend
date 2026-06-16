package com.uglyphotos.domain.like;

import com.uglyphotos.domain.common.DomainException;

import java.time.Instant;
import java.util.UUID;

public record PostLike(
        UUID id,
        UUID userId,
        UUID postId,
        UUID exposureId,
        Instant createdAt
) {

    public PostLike {
        if (userId == null || postId == null || exposureId == null) {
            throw new DomainException("LIKE_TARGET_REQUIRED", "Like target is required.");
        }
    }

    public static PostLike create(UUID userId, UUID postId, UUID exposureId, Instant now) {
        return new PostLike(UUID.randomUUID(), userId, postId, exposureId, now);
    }
}
