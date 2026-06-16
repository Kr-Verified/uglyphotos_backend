package com.uglyphotos.application.post.repository;

import com.uglyphotos.domain.post.PostExposure;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PostExposureRepository {

    PostExposure save(PostExposure exposure);

    Optional<PostExposure> findById(UUID id);

    List<PostExposure> findByGroupId(UUID groupId);

    List<PostExposure> findByGroupIdAndCategoryId(UUID groupId, UUID categoryId);
}
