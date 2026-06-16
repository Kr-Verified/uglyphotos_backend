package com.uglyphotos.application.auth.service;

import com.uglyphotos.application.auth.port.PasswordHasher;
import com.uglyphotos.application.auth.port.TokenIssuer;
import com.uglyphotos.application.auth.repository.UserRepository;
import com.uglyphotos.domain.common.DomainException;
import com.uglyphotos.domain.user.User;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final TokenIssuer tokenIssuer;
    private final Clock clock;

    public AuthService(
            UserRepository userRepository,
            PasswordHasher passwordHasher,
            TokenIssuer tokenIssuer,
            Clock clock
    ) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.tokenIssuer = tokenIssuer;
        this.clock = clock;
    }

    public AuthResult signup(String email, String password, String nickname, String profileImageUrl) {
        if (password == null || password.length() < 8) {
            throw new DomainException("AUTH_PASSWORD_TOO_SHORT", "Password must be at least 8 characters.");
        }
        if (userRepository.existsByEmail(normalizeEmail(email))) {
            throw new DomainException("AUTH_EMAIL_DUPLICATED", "Email already exists.");
        }
        User user = User.create(email, passwordHasher.hash(password), nickname, profileImageUrl, clock.instant());
        userRepository.save(user);
        return new AuthResult(user, tokenIssuer.issue(user.id()));
    }

    public AuthResult login(String email, String password) {
        User user = userRepository.findByEmail(normalizeEmail(email))
                .orElseThrow(() -> new DomainException("AUTH_INVALID_CREDENTIALS", "Invalid email or password."));
        if (!passwordHasher.matches(password, user.passwordHash())) {
            throw new DomainException("AUTH_INVALID_CREDENTIALS", "Invalid email or password.");
        }
        return new AuthResult(user, tokenIssuer.issue(user.id()));
    }

    public User me(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new DomainException("USER_NOT_FOUND", "User not found."));
    }

    private String normalizeEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new DomainException("USER_EMAIL_REQUIRED", "Email is required.");
        }
        return email.trim().toLowerCase();
    }

    public record AuthResult(User user, String accessToken) {
    }
}
