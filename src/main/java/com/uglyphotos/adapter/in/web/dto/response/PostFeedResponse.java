package com.uglyphotos.adapter.in.web.dto.response;

import com.uglyphotos.application.post.dto.PostFeedItem;

import java.time.Instant;
import java.util.UUID;

public record PostFeedResponse(
        UUID postId,
        UUID exposureId,
        UUID authorId,
        UUID categoryId,
        UUID groupId,
        String exposureTier,
        String title,
        String content,
        String description,
        String imageUrl,
        String thumbnailUrl,
        String status,
        long likeCount,
        long viewCount,
        Instant createdAt,
        Instant exposedAt
) {
    public static PostFeedResponse from(PostFeedItem item) {
        return new PostFeedResponse(
                item.post().id(),
                item.exposure().id(),
                item.post().authorId(),
                item.post().categoryId(),
                item.exposure().groupId(),
                item.exposure().exposureTier().name(),
                item.post().title(),
                item.post().content(),
                item.post().description(),
                item.post().imageUrl(),
                item.post().thumbnailUrl(),
                item.post().status().name(),
                item.likeCount(),
                item.viewCount(),
                item.post().createdAt(),
                item.exposure().exposedAt()
        );
    }
}
