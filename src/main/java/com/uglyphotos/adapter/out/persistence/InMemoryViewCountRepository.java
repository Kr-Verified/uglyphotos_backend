package com.uglyphotos.adapter.out.persistence;

import com.uglyphotos.application.view.repository.ViewCountRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryViewCountRepository implements ViewCountRepository {

    private final ConcurrentMap<UUID, AtomicLong> viewCounts = new ConcurrentHashMap<>();

    @Override
    public long increment(UUID exposureId) {
        return viewCounts.computeIfAbsent(exposureId, ignored -> new AtomicLong()).incrementAndGet();
    }

    @Override
    public long countByExposureId(UUID exposureId) {
        return viewCounts.getOrDefault(exposureId, new AtomicLong()).get();
    }
}
