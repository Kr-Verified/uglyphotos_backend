package com.uglyphotos.application.post.service;

import com.uglyphotos.application.category.service.CategoryService;
import com.uglyphotos.application.group.service.GroupService;
import com.uglyphotos.application.like.repository.LikeRepository;
import com.uglyphotos.application.post.dto.PostFeedItem;
import com.uglyphotos.application.post.repository.PostExposureRepository;
import com.uglyphotos.application.post.repository.PostRepository;
import com.uglyphotos.application.view.repository.ViewCountRepository;
import com.uglyphotos.domain.category.Category;
import com.uglyphotos.domain.common.DomainException;
import com.uglyphotos.domain.group.Group;
import com.uglyphotos.domain.post.Post;
import com.uglyphotos.domain.post.PostExposure;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final PostExposureRepository exposureRepository;
    private final CategoryService categoryService;
    private final GroupService groupService;
    private final LikeRepository likeRepository;
    private final ViewCountRepository viewCountRepository;
    private final Clock clock;

    public PostService(
            PostRepository postRepository,
            PostExposureRepository exposureRepository,
            CategoryService categoryService,
            GroupService groupService,
            LikeRepository likeRepository,
            ViewCountRepository viewCountRepository,
            Clock clock
    ) {
        this.postRepository = postRepository;
        this.exposureRepository = exposureRepository;
        this.categoryService = categoryService;
        this.groupService = groupService;
        this.likeRepository = likeRepository;
        this.viewCountRepository = viewCountRepository;
        this.clock = clock;
    }

    public PostFeedItem create(
            UUID authorId,
            UUID groupId,
            UUID categoryId,
            String title,
            String content,
            String description,
            String imageUrl,
            String thumbnailUrl,
            boolean consentChecked,
            boolean sensitiveConsentChecked
    ) {
        groupService.requireMember(groupId, authorId);
        Group group = groupService.get(groupId);
        Category category = categoryService.get(categoryId);
        Post post = postRepository.save(Post.create(
                authorId,
                category,
                groupId,
                title,
                content,
                description,
                imageUrl,
                thumbnailUrl,
                consentChecked,
                sensitiveConsentChecked,
                clock.instant()
        ));
        PostExposure exposure = exposureRepository.save(PostExposure.createInitial(
                post.id(),
                group.tier(),
                group.id(),
                category.id(),
                clock.instant()
        ));
        return new PostFeedItem(post, exposure, 0, 0);
    }

    public List<PostFeedItem> groupFeed(UUID groupId, UUID userId) {
        groupService.requireMember(groupId, userId);
        return exposureRepository.findByGroupId(groupId).stream()
                .map(this::toFeedItem)
                .sorted(Comparator.comparing((PostFeedItem item) -> item.exposure().exposedAt()).reversed())
                .toList();
    }

    public List<PostFeedItem> categoryFeed(UUID groupId, UUID categoryId, UUID userId) {
        groupService.requireMember(groupId, userId);
        return exposureRepository.findByGroupIdAndCategoryId(groupId, categoryId).stream()
                .map(this::toFeedItem)
                .sorted(Comparator.comparing((PostFeedItem item) -> item.exposure().exposedAt()).reversed())
                .toList();
    }

    public Post get(UUID postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new DomainException("POST_NOT_FOUND", "Post not found."));
    }

    public PostFeedItem getByExposure(UUID exposureId, UUID userId) {
        PostExposure exposure = exposureRepository.findById(exposureId)
                .orElseThrow(() -> new DomainException("EXPOSURE_NOT_FOUND", "Exposure not found."));
        groupService.requireMember(exposure.groupId(), userId);
        viewCountRepository.increment(exposure.id());
        return toFeedItem(exposure);
    }

    public PostFeedItem toFeedItem(PostExposure exposure) {
        Post post = get(exposure.postId());
        return new PostFeedItem(
                post,
                exposure,
                likeRepository.countByExposureId(exposure.id()),
                viewCountRepository.countByExposureId(exposure.id())
        );
    }
}
