package com.uglyphotos.adapter.in.web.dto.response;

import com.uglyphotos.domain.group.Group;

import java.time.Instant;
import java.util.UUID;

public record GroupResponse(
        UUID id,
        String name,
        String description,
        String tier,
        UUID parentGroupId,
        String inviteCode,
        UUID ownerId,
        String status,
        Instant createdAt,
        Instant updatedAt
) {
    public static GroupResponse from(Group group) {
        return new GroupResponse(
                group.id(),
                group.name(),
                group.description(),
                group.tier().name(),
                group.parentGroupId(),
                group.inviteCode(),
                group.ownerId(),
                group.status().name(),
                group.createdAt(),
                group.updatedAt()
        );
    }
}
