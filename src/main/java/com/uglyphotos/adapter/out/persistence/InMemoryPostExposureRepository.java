package com.uglyphotos.adapter.out.persistence;

import com.uglyphotos.application.post.repository.PostExposureRepository;
import com.uglyphotos.domain.post.PostExposure;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryPostExposureRepository implements PostExposureRepository {

    private final Map<UUID, PostExposure> exposures = new ConcurrentHashMap<>();

    @Override
    public PostExposure save(PostExposure exposure) {
        exposures.put(exposure.id(), exposure);
        return exposure;
    }

    @Override
    public Optional<PostExposure> findById(UUID id) {
        return Optional.ofNullable(exposures.get(id));
    }

    @Override
    public List<PostExposure> findByGroupId(UUID groupId) {
        return exposures.values().stream()
                .filter(exposure -> exposure.groupId().equals(groupId))
                .sorted(Comparator.comparing(PostExposure::exposedAt).reversed())
                .toList();
    }

    @Override
    public List<PostExposure> findByGroupIdAndCategoryId(UUID groupId, UUID categoryId) {
        return exposures.values().stream()
                .filter(exposure -> exposure.groupId().equals(groupId) && exposure.categoryId().equals(categoryId))
                .sorted(Comparator.comparing(PostExposure::exposedAt).reversed())
                .toList();
    }
}
