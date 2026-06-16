package com.uglyphotos.adapter.in.web.controller;

import com.uglyphotos.adapter.in.web.dto.request.CreateGroupRequest;
import com.uglyphotos.adapter.in.web.dto.request.JoinGroupRequest;
import com.uglyphotos.adapter.in.web.dto.response.GroupMemberResponse;
import com.uglyphotos.adapter.in.web.dto.response.GroupResponse;
import com.uglyphotos.adapter.in.web.security.CurrentUserResolver;
import com.uglyphotos.application.group.service.GroupService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupService groupService;
    private final CurrentUserResolver currentUserResolver;

    public GroupController(GroupService groupService, CurrentUserResolver currentUserResolver) {
        this.groupService = groupService;
        this.currentUserResolver = currentUserResolver;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GroupResponse create(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @Valid @RequestBody CreateGroupRequest request
    ) {
        UUID ownerId = currentUserResolver.requireUserId(authorization);
        return GroupResponse.from(groupService.create(
                ownerId,
                request.name(),
                request.description(),
                request.tier(),
                request.parentGroupId(),
                request.inviteCode()
        ));
    }

    @PostMapping("/join")
    public GroupResponse join(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @Valid @RequestBody JoinGroupRequest request
    ) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return GroupResponse.from(groupService.join(userId, request.inviteCode()));
    }

    @GetMapping("/my")
    public List<GroupResponse> myGroups(@RequestHeader(value = "Authorization", required = false) String authorization) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return groupService.myGroups(userId).stream()
                .map(GroupResponse::from)
                .toList();
    }

    @GetMapping("/{groupId}")
    public GroupResponse get(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @PathVariable UUID groupId
    ) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        groupService.requireMember(groupId, userId);
        return GroupResponse.from(groupService.get(groupId));
    }

    @GetMapping("/{groupId}/members")
    public List<GroupMemberResponse> members(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @PathVariable UUID groupId
    ) {
        UUID userId = currentUserResolver.requireUserId(authorization);
        return groupService.members(groupId, userId).stream()
                .map(GroupMemberResponse::from)
                .toList();
    }
}
