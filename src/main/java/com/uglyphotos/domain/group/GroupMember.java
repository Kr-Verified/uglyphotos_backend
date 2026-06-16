package com.uglyphotos.domain.group;

import com.uglyphotos.domain.common.DomainException;

import java.time.Instant;
import java.util.UUID;

public record GroupMember(
        UUID id,
        UUID groupId,
        UUID userId,
        GroupMemberRole role,
        Instant joinedAt
) {

    public GroupMember {
        if (groupId == null || userId == null) {
            throw new DomainException("GROUP_MEMBER_TARGET_REQUIRED", "Group member target is required.");
        }
        if (role == null) {
            throw new DomainException("GROUP_MEMBER_ROLE_REQUIRED", "Group member role is required.");
        }
    }

    public static GroupMember create(UUID groupId, UUID userId, GroupMemberRole role, Instant now) {
        return new GroupMember(UUID.randomUUID(), groupId, userId, role, now);
    }
}
