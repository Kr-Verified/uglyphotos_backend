package com.uglyphotos.adapter.in.web.dto.response;

import com.uglyphotos.domain.user.User;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String email,
        String nickname,
        String profileImageUrl,
        String role,
        String status
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.id(),
                user.email(),
                user.nickname(),
                user.profileImageUrl(),
                user.role().name(),
                user.status().name()
        );
    }
}
