package com.uglyphotos.application.group.service;

import com.uglyphotos.application.group.repository.GroupMemberRepository;
import com.uglyphotos.application.group.repository.GroupRepository;
import com.uglyphotos.domain.common.DomainException;
import com.uglyphotos.domain.group.Group;
import com.uglyphotos.domain.group.GroupMember;
import com.uglyphotos.domain.group.GroupMemberRole;
import com.uglyphotos.domain.group.GroupTier;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.List;
import java.util.UUID;

@Service
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;
    private final Clock clock;

    public GroupService(
            GroupRepository groupRepository,
            GroupMemberRepository groupMemberRepository,
            Clock clock
    ) {
        this.groupRepository = groupRepository;
        this.groupMemberRepository = groupMemberRepository;
        this.clock = clock;
    }

    public Group create(UUID ownerId, String name, String description, GroupTier tier, UUID parentGroupId, String inviteCode) {
        if (parentGroupId != null) {
            groupRepository.findById(parentGroupId)
                    .orElseThrow(() -> new DomainException("GROUP_PARENT_NOT_FOUND", "Parent group not found."));
        }
        Group group = groupRepository.save(Group.create(name, description, tier, parentGroupId, inviteCode, ownerId, clock.instant()));
        groupMemberRepository.save(GroupMember.create(group.id(), ownerId, GroupMemberRole.OWNER, clock.instant()));
        return group;
    }

    public Group join(UUID userId, String inviteCode) {
        Group group = groupRepository.findByInviteCode(inviteCode)
                .orElseThrow(() -> new DomainException("GROUP_INVITE_CODE_INVALID", "Invite code is invalid."));
        groupMemberRepository.findByGroupIdAndUserId(group.id(), userId)
                .ifPresent(member -> {
                    throw new DomainException("GROUP_ALREADY_JOINED", "Already joined this group.");
                });
        groupMemberRepository.save(GroupMember.create(group.id(), userId, GroupMemberRole.MEMBER, clock.instant()));
        return group;
    }

    public Group get(UUID groupId) {
        return groupRepository.findById(groupId)
                .orElseThrow(() -> new DomainException("GROUP_NOT_FOUND", "Group not found."));
    }

    public List<Group> myGroups(UUID userId) {
        return groupRepository.findByMemberUserId(userId);
    }

    public void requireMember(UUID groupId, UUID userId) {
        Group group = get(groupId);
        if (group.isPublicTier()) {
            return;
        }
        groupMemberRepository.findByGroupIdAndUserId(groupId, userId)
                .orElseThrow(() -> new DomainException("GROUP_ACCESS_DENIED", "Group membership is required."));
    }

    public List<GroupMember> members(UUID groupId, UUID userId) {
        requireMember(groupId, userId);
        return groupMemberRepository.findByGroupId(groupId);
    }
}
