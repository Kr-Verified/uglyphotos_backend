package com.uglyphotos.adapter.in.web.controller;

import com.uglyphotos.adapter.in.web.dto.request.CreatePostRequest;
import com.uglyphotos.adapter.in.web.dto.response.PostFeedResponse;
import com.uglyphotos.adapter.in.web.security.CurrentUserResolver;
import com.uglyphotos.application.post.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class PostController {

    private final PostService postService;
    private final CurrentUserResolver currentUserResolver;

    public PostController(PostService postService, CurrentUserResolver currentUserResolver) {
        this.postService = postService;
        this.currentUserResolver = currentUserResolver;
    }

    @PostMapping("/groups/{groupId}/posts")
    @ResponseStatus(HttpStatus.CREATED)
    public PostFeedResponse create(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @PathVariable UUID groupId,
            @Valid @RequestBody CreatePostRequest request
    ) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return PostFeedResponse.from(postService.create(
                userId,
                groupId,
                request.categoryId(),
                request.title(),
                request.content(),
                request.description(),
                request.imageUrl(),
                request.thumbnailUrl(),
                request.consentChecked(),
                request.sensitiveConsentChecked()
        ));
    }

    @GetMapping("/groups/{groupId}/posts")
    public List<PostFeedResponse> groupFeed(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @PathVariable UUID groupId
    ) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return postService.groupFeed(groupId, userId).stream()
                .map(PostFeedResponse::from)
                .toList();
    }

    @GetMapping("/groups/{groupId}/categories/{categoryId}/posts")
    public List<PostFeedResponse> categoryFeed(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @PathVariable UUID groupId,
            @PathVariable UUID categoryId
    ) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return postService.categoryFeed(groupId, categoryId, userId).stream()
                .map(PostFeedResponse::from)
                .toList();
    }

    @GetMapping("/exposures/{exposureId}/posts")
    public PostFeedResponse getByExposure(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @PathVariable UUID exposureId
    ) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return PostFeedResponse.from(postService.getByExposure(exposureId, userId));
    }
}
