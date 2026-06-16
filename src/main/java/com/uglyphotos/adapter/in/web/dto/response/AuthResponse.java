package com.uglyphotos.adapter.in.web.dto.response;

import com.uglyphotos.application.auth.service.AuthService;

public record AuthResponse(
        String accessToken,
        UserResponse user
) {
    public static AuthResponse from(AuthService.AuthResult result) {
        return new AuthResponse(result.accessToken(), UserResponse.from(result.user()));
    }
}
