package com.uglyphotos.domain.group;

import com.uglyphotos.domain.common.DomainException;

import java.time.Instant;
import java.util.UUID;

public record Group(
        UUID id,
        String name,
        String description,
        GroupTier tier,
        UUID parentGroupId,
        String inviteCode,
        UUID ownerId,
        GroupStatus status,
        Instant createdAt,
        Instant updatedAt
) {

    public Group {
        if (name == null || name.isBlank()) {
            throw new DomainException("GROUP_NAME_REQUIRED", "Group name is required.");
        }
        if (tier == null) {
            throw new DomainException("GROUP_TIER_REQUIRED", "Group tier is required.");
        }
        if (inviteCode == null || inviteCode.isBlank()) {
            throw new DomainException("GROUP_INVITE_CODE_REQUIRED", "Group invite code is required.");
        }
        if (ownerId == null) {
            throw new DomainException("GROUP_OWNER_REQUIRED", "Group owner is required.");
        }
    }

    public static Group create(
            String name,
            String description,
            GroupTier tier,
            UUID parentGroupId,
            String inviteCode,
            UUID ownerId,
            Instant now
    ) {
        return new Group(
                UUID.randomUUID(),
                name.trim(),
                description,
                tier,
                parentGroupId,
                inviteCode.trim(),
                ownerId,
                GroupStatus.ACTIVE,
                now,
                now
        );
    }

    public boolean isPublicTier() {
        return tier == GroupTier.UNIVERSE || tier == GroupTier.ARCHIVE;
    }
}
