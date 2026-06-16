package com.uglyphotos.adapter.out.persistence;

import com.uglyphotos.application.group.repository.GroupMemberRepository;
import com.uglyphotos.application.group.repository.GroupRepository;
import com.uglyphotos.domain.group.Group;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryGroupRepository implements GroupRepository {

    private final Map<UUID, Group> groups = new ConcurrentHashMap<>();
    private final GroupMemberRepository groupMemberRepository;

    public InMemoryGroupRepository(GroupMemberRepository groupMemberRepository) {
        this.groupMemberRepository = groupMemberRepository;
    }

    @Override
    public Group save(Group group) {
        groups.put(group.id(), group);
        return group;
    }

    @Override
    public Optional<Group> findById(UUID id) {
        return Optional.ofNullable(groups.get(id));
    }

    @Override
    public Optional<Group> findByInviteCode(String inviteCode) {
        return groups.values().stream()
                .filter(group -> group.inviteCode().equals(inviteCode))
                .findFirst();
    }

    @Override
    public List<Group> findByMemberUserId(UUID userId) {
        return groupMemberRepository.findByUserId(userId).stream()
                .map(member -> groups.get(member.groupId()))
                .filter(group -> group != null)
                .sorted(Comparator.comparing(Group::createdAt))
                .toList();
    }
}
