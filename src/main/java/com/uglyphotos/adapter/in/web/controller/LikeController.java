package com.uglyphotos.adapter.in.web.controller;

import com.uglyphotos.adapter.in.web.dto.response.LikeCountResponse;
import com.uglyphotos.adapter.in.web.security.CurrentUserResolver;
import com.uglyphotos.application.like.service.LikeService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/exposures/{exposureId}/likes")
public class LikeController {

    private final LikeService likeService;
    private final CurrentUserResolver currentUserResolver;

    public LikeController(LikeService likeService, CurrentUserResolver currentUserResolver) {
        this.likeService = likeService;
        this.currentUserResolver = currentUserResolver;
    }

    @PostMapping
    public LikeCountResponse like(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @PathVariable UUID exposureId
    ) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return new LikeCountResponse(likeService.like(userId, exposureId));
    }

    @DeleteMapping
    public LikeCountResponse unlike(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @PathVariable UUID exposureId
    ) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return new LikeCountResponse(likeService.unlike(userId, exposureId));
    }

    @GetMapping("/count")
    public LikeCountResponse count(@PathVariable UUID exposureId) {
        return new LikeCountResponse(likeService.count(exposureId));
    }
}
