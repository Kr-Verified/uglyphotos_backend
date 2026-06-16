package com.uglyphotos.adapter.in.web.controller;

import com.uglyphotos.adapter.in.web.dto.request.LoginRequest;
import com.uglyphotos.adapter.in.web.dto.request.SignupRequest;
import com.uglyphotos.adapter.in.web.dto.response.AuthResponse;
import com.uglyphotos.adapter.in.web.dto.response.UserResponse;
import com.uglyphotos.adapter.in.web.security.CurrentUserResolver;
import com.uglyphotos.application.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final CurrentUserResolver currentUserResolver;

    public AuthController(AuthService authService, CurrentUserResolver currentUserResolver) {
        this.authService = authService;
        this.currentUserResolver = currentUserResolver;
    }

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse signup(@Valid @RequestBody SignupRequest request) {
        return AuthResponse.from(authService.signup(
                request.email(),
                request.password(),
                request.nickname(),
                request.profileImageUrl()
        ));
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return AuthResponse.from(authService.login(request.email(), request.password()));
    }

    @GetMapping("/me")
    public UserResponse me(@RequestHeader(value = "Authorization", required = false) String authorization) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return UserResponse.from(authService.me(userId));
    }
}
