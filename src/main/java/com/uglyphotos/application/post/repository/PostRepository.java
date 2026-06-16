package com.uglyphotos.application.post.repository;

import com.uglyphotos.domain.post.Post;

import java.util.Optional;
import java.util.UUID;

public interface PostRepository {

    Post save(Post post);

    Optional<Post> findById(UUID id);
}
