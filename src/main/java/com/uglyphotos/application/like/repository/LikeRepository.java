package com.uglyphotos.application.like.repository;

import com.uglyphotos.domain.like.PostLike;

import java.util.Optional;
import java.util.UUID;

public interface LikeRepository {

    PostLike save(PostLike like);

    void deleteByUserIdAndExposureId(UUID userId, UUID exposureId);

    Optional<PostLike> findByUserIdAndExposureId(UUID userId, UUID exposureId);

    long countByExposureId(UUID exposureId);
}
