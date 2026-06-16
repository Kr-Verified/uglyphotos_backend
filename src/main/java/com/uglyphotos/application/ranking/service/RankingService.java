package com.uglyphotos.application.ranking.service;

import com.uglyphotos.application.post.repository.PostExposureRepository;
import com.uglyphotos.application.post.dto.PostFeedItem;
import com.uglyphotos.application.post.service.PostService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class RankingService {

    private final PostExposureRepository exposureRepository;
    private final PostService postService;

    public RankingService(PostExposureRepository exposureRepository, PostService postService) {
        this.exposureRepository = exposureRepository;
        this.postService = postService;
    }

    public List<PostFeedItem> byGroup(UUID groupId) {
        return exposureRepository.findByGroupId(groupId).stream()
                .map(postService::toFeedItem)
                .sorted(rankingComparator())
                .toList();
    }

    public List<PostFeedItem> byGroupAndCategory(UUID groupId, UUID categoryId) {
        return exposureRepository.findByGroupIdAndCategoryId(groupId, categoryId).stream()
                .map(postService::toFeedItem)
                .sorted(rankingComparator())
                .toList();
    }

    private Comparator<PostFeedItem> rankingComparator() {
        return Comparator.comparingLong(PostFeedItem::likeCount)
                .thenComparingLong(PostFeedItem::viewCount)
                .thenComparing(item -> item.exposure().exposedAt())
                .reversed();
    }
}
