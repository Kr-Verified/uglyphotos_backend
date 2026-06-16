package com.uglyphotos.adapter.in.web.exception;

import com.uglyphotos.adapter.in.web.dto.base.ApiErrorResponse;
import com.uglyphotos.domain.common.DomainException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Clock;
import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final Clock clock;

    public GlobalExceptionHandler(Clock clock) {
        this.clock = clock;
    }

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ApiErrorResponse> handleDomainException(DomainException exception) {
        HttpStatus status = switch (exception.code()) {
            case "AUTH_INVALID_CREDENTIALS", "AUTH_REQUIRED" -> HttpStatus.UNAUTHORIZED;
            case "GROUP_ACCESS_DENIED" -> HttpStatus.FORBIDDEN;
            case "CATEGORY_NOT_FOUND", "GROUP_NOT_FOUND", "POST_NOT_FOUND", "EXPOSURE_NOT_FOUND", "USER_NOT_FOUND" -> HttpStatus.NOT_FOUND;
            default -> HttpStatus.BAD_REQUEST;
        };
        return ResponseEntity.status(status).body(new ApiErrorResponse(exception.code(), exception.getMessage(), Instant.now(clock)));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationException(MethodArgumentNotValidException exception) {
        String message = exception.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(error -> error.getField() + " " + error.getDefaultMessage())
                .orElse("Request validation failed.");
        return ResponseEntity.badRequest().body(new ApiErrorResponse("REQUEST_INVALID", message, Instant.now(clock)));
    }
}
