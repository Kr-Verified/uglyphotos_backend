package com.uglyphotos.infrastructure.security;

import com.uglyphotos.application.auth.port.TokenIssuer;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryTokenIssuer implements TokenIssuer {

    private final SecureRandom secureRandom = new SecureRandom();
    private final Map<String, UUID> tokens = new ConcurrentHashMap<>();

    @Override
    public String issue(UUID userId) {
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        tokens.put(token, userId);
        return token;
    }

    @Override
    public Optional<UUID> resolve(String token) {
        return Optional.ofNullable(tokens.get(token));
    }
}
