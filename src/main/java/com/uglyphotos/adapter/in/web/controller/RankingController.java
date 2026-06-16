package com.uglyphotos.adapter.in.web.controller;

import com.uglyphotos.adapter.in.web.dto.response.PostFeedResponse;
import com.uglyphotos.application.ranking.service.RankingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/groups/{groupId}")
public class RankingController {

    private final RankingService rankingService;

    public RankingController(RankingService rankingService) {
        this.rankingService = rankingService;
    }

    @GetMapping("/rankings")
    public List<PostFeedResponse> groupRankings(@PathVariable UUID groupId) {
        return rankingService.byGroup(groupId).stream()
                .map(PostFeedResponse::from)
                .toList();
    }

    @GetMapping("/categories/{categoryId}/rankings")
    public List<PostFeedResponse> categoryRankings(@PathVariable UUID groupId, @PathVariable UUID categoryId) {
        return rankingService.byGroupAndCategory(groupId, categoryId).stream()
                .map(PostFeedResponse::from)
                .toList();
    }
}
