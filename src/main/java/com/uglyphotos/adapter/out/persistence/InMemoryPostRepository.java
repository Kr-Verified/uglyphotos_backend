package com.uglyphotos.adapter.out.persistence;

import com.uglyphotos.application.post.repository.PostRepository;
import com.uglyphotos.domain.post.Post;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryPostRepository implements PostRepository {

    private final Map<UUID, Post> posts = new ConcurrentHashMap<>();

    @Override
    public Post save(Post post) {
        posts.put(post.id(), post);
        return post;
    }

    @Override
    public Optional<Post> findById(UUID id) {
        return Optional.ofNullable(posts.get(id));
    }
}
