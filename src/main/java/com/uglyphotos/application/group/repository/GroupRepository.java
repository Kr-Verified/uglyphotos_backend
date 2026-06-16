package com.uglyphotos.application.group.repository;

import com.uglyphotos.domain.group.Group;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GroupRepository {

    Group save(Group group);

    Optional<Group> findById(UUID id);

    Optional<Group> findByInviteCode(String inviteCode);

    List<Group> findByMemberUserId(UUID userId);
}
