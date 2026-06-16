package com.uglyphotos.adapter.in.web.dto.request;

import com.uglyphotos.domain.group.GroupTier;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateGroupRequest(
        @NotBlank String name,
        String description,
        @NotNull GroupTier tier,
        UUID parentGroupId,
        @NotBlank String inviteCode
) {
}
