package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostRepository {

  ConcurrentHashMap<Long, Post> map;
  AtomicLong nextId;

  public PostRepository() {
    this.map = new ConcurrentHashMap<>();
    this.nextId = new AtomicLong(0);
  }

  public List<Post> all() {
    return map.values()
            .stream()
            .filter(post -> !post.isRemoved())
            .toList();
  }


  public Optional<Post> getById(long id) {
    Post post = map.get(id);
    if (post == null || post.isRemoved()) {
      return Optional.empty();
    }
    return Optional.of(post);
  }

  public Post save(Post post) {
    if (post.getId() == 0) {
      long id = nextId.incrementAndGet();
      Post newPost = new Post(id, post.getContent());
      newPost.setRemoved(false);
      map.put(id, newPost);
      return newPost;
    } else {
      Post existing = map.get(post.getId());
      if (existing == null || existing.isRemoved()) {
        throw new NotFoundException();
      }
      existing.setContent(post.getContent());
      return existing;
    }
  }

  public void removeById(long id) {
    Post post = map.get(id);
    if (post == null || post.isRemoved()) {
      throw new NotFoundException();
    }
    post.setRemoved(true);
  }
}
