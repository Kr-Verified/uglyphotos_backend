package com.uglyphotos.adapter.in.web.dto.response;

import com.uglyphotos.domain.group.GroupMember;

import java.time.Instant;
import java.util.UUID;

public record GroupMemberResponse(
        UUID id,
        UUID groupId,
        UUID userId,
        String role,
        Instant joinedAt
) {
    public static GroupMemberResponse from(GroupMember member) {
        return new GroupMemberResponse(
                member.id(),
                member.groupId(),
                member.userId(),
                member.role().name(),
                member.joinedAt()
        );
    }
}
