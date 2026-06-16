package com.uglyphotos.domain.user;

import com.uglyphotos.domain.common.DomainException;

import java.time.Instant;
import java.util.UUID;

public record User(
        UUID id,
        String email,
        String passwordHash,
        String nickname,
        String profileImageUrl,
        UserRole role,
        UserStatus status,
        Instant createdAt,
        Instant updatedAt
) {

    public User {
        if (email == null || email.isBlank()) {
            throw new DomainException("USER_EMAIL_REQUIRED", "Email is required.");
        }
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new DomainException("USER_PASSWORD_REQUIRED", "Password is required.");
        }
        if (nickname == null || nickname.isBlank()) {
            throw new DomainException("USER_NICKNAME_REQUIRED", "Nickname is required.");
        }
    }

    public static User create(String email, String passwordHash, String nickname, String profileImageUrl, Instant now) {
        return new User(
                UUID.randomUUID(),
                email.trim().toLowerCase(),
                passwordHash,
                nickname.trim(),
                profileImageUrl,
                UserRole.USER,
                UserStatus.ACTIVE,
                now,
                now
        );
    }
}
