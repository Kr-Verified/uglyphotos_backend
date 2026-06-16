package com.uglyphotos.application.like.service;

import com.uglyphotos.application.like.repository.LikeRepository;
import com.uglyphotos.application.post.repository.PostExposureRepository;
import com.uglyphotos.application.post.repository.PostRepository;
import com.uglyphotos.domain.common.DomainException;
import com.uglyphotos.domain.like.PostLike;
import com.uglyphotos.domain.post.PostExposure;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.UUID;

@Service
public class LikeService {

    private final LikeRepository likeRepository;
    private final PostExposureRepository exposureRepository;
    private final PostRepository postRepository;
    private final Clock clock;

    public LikeService(
            LikeRepository likeRepository,
            PostExposureRepository exposureRepository,
            PostRepository postRepository,
            Clock clock
    ) {
        this.likeRepository = likeRepository;
        this.exposureRepository = exposureRepository;
        this.postRepository = postRepository;
        this.clock = clock;
    }

    public long like(UUID userId, UUID exposureId) {
        PostExposure exposure = exposureRepository.findById(exposureId)
                .orElseThrow(() -> new DomainException("EXPOSURE_NOT_FOUND", "Exposure not found."));
        likeRepository.findByUserIdAndExposureId(userId, exposureId)
                .ifPresent(like -> {
                    throw new DomainException("LIKE_ALREADY_EXISTS", "Already liked this exposure.");
                });
        postRepository.findById(exposure.postId())
                .orElseThrow(() -> new DomainException("POST_NOT_FOUND", "Post not found."));
        likeRepository.save(PostLike.create(userId, exposure.postId(), exposureId, clock.instant()));
        return likeRepository.countByExposureId(exposureId);
    }

    public long unlike(UUID userId, UUID exposureId) {
        likeRepository.deleteByUserIdAndExposureId(userId, exposureId);
        return likeRepository.countByExposureId(exposureId);
    }

    public long count(UUID exposureId) {
        return likeRepository.countByExposureId(exposureId);
    }
}
