package com.uglyphotos.application.auth.port;

import java.util.Optional;
import java.util.UUID;

public interface TokenIssuer {

    String issue(UUID userId);

    Optional<UUID> resolve(String token);
}
