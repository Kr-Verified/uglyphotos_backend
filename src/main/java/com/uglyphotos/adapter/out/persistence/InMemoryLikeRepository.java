package com.uglyphotos.adapter.out.persistence;

import com.uglyphotos.application.like.repository.LikeRepository;
import com.uglyphotos.domain.common.DomainException;
import com.uglyphotos.domain.like.PostLike;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryLikeRepository implements LikeRepository {

    private final Map<UUID, PostLike> likes = new ConcurrentHashMap<>();

    @Override
    public PostLike save(PostLike like) {
        findByUserIdAndExposureId(like.userId(), like.exposureId())
                .ifPresent(existing -> {
                    throw new DomainException("LIKE_ALREADY_EXISTS", "Already liked this exposure.");
                });
        likes.put(like.id(), like);
        return like;
    }

    @Override
    public void deleteByUserIdAndExposureId(UUID userId, UUID exposureId) {
        findByUserIdAndExposureId(userId, exposureId)
                .ifPresent(like -> likes.remove(like.id()));
    }

    @Override
    public Optional<PostLike> findByUserIdAndExposureId(UUID userId, UUID exposureId) {
        return likes.values().stream()
                .filter(like -> like.userId().equals(userId) && like.exposureId().equals(exposureId))
                .findFirst();
    }

    @Override
    public long countByExposureId(UUID exposureId) {
        return likes.values().stream()
                .filter(like -> like.exposureId().equals(exposureId))
                .count();
    }
}
