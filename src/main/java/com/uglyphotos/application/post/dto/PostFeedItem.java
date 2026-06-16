package com.uglyphotos.application.post.dto;

import com.uglyphotos.domain.post.Post;
import com.uglyphotos.domain.post.PostExposure;

public record PostFeedItem(
        Post post,
        PostExposure exposure,
        long likeCount,
        long viewCount
) {
}
