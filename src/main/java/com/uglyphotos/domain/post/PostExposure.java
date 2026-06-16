package com.uglyphotos.domain.post;

import com.uglyphotos.domain.common.DomainException;
import com.uglyphotos.domain.group.GroupTier;

import java.time.Instant;
import java.util.UUID;

public record PostExposure(
        UUID id,
        UUID postId,
        GroupTier exposureTier,
        UUID groupId,
        UUID categoryId,
        ExposureStatus status,
        Instant exposedAt,
        UUID promotedFromExposureId
) {

    public PostExposure {
        if (postId == null || exposureTier == null || groupId == null || categoryId == null) {
            throw new DomainException("EXPOSURE_TARGET_REQUIRED", "Exposure target is required.");
        }
    }

    public static PostExposure createInitial(UUID postId, GroupTier exposureTier, UUID groupId, UUID categoryId, Instant now) {
        return new PostExposure(
                UUID.randomUUID(),
                postId,
                exposureTier,
                groupId,
                categoryId,
                ExposureStatus.ACTIVE,
                now,
                null
        );
    }
}
