package com.uglyphotos.adapter.in.web.dto.base;

import java.time.Instant;

public record ApiErrorResponse(
        String code,
        String message,
        Instant timestamp
) {
}
