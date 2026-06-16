package com.uglyphotos.adapter.in.web.security;

import com.uglyphotos.application.auth.port.TokenIssuer;
import com.uglyphotos.domain.common.DomainException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CurrentUserResolver {

    private final TokenIssuer tokenIssuer;

    public CurrentUserResolver(TokenIssuer tokenIssuer) {
        this.tokenIssuer = tokenIssuer;
    }

    public UUID requireUserId(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new DomainException("AUTH_REQUIRED", "Bearer token is required.");
        }
        String token = authorizationHeader.substring("Bearer ".length());
        return tokenIssuer.resolve(token)
                .orElseThrow(() -> new DomainException("AUTH_REQUIRED", "Bearer token is invalid."));
    }
}
