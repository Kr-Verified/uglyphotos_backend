package com.uglyphotos.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;

public record JoinGroupRequest(@NotBlank String inviteCode) {
}
