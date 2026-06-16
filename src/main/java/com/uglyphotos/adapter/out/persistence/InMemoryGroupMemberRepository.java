package com.uglyphotos.adapter.out.persistence;

import com.uglyphotos.application.group.repository.GroupMemberRepository;
import com.uglyphotos.domain.group.GroupMember;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryGroupMemberRepository implements GroupMemberRepository {

    private final Map<UUID, GroupMember> members = new ConcurrentHashMap<>();

    @Override
    public GroupMember save(GroupMember member) {
        members.put(member.id(), member);
        return member;
    }

    @Override
    public Optional<GroupMember> findByGroupIdAndUserId(UUID groupId, UUID userId) {
        return members.values().stream()
                .filter(member -> member.groupId().equals(groupId) && member.userId().equals(userId))
                .findFirst();
    }

    @Override
    public List<GroupMember> findByGroupId(UUID groupId) {
        return members.values().stream()
                .filter(member -> member.groupId().equals(groupId))
                .sorted(Comparator.comparing(GroupMember::joinedAt))
                .toList();
    }

    @Override
    public List<GroupMember> findByUserId(UUID userId) {
        return members.values().stream()
                .filter(member -> member.userId().equals(userId))
                .sorted(Comparator.comparing(GroupMember::joinedAt))
                .toList();
    }
}
