package ru.netology.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.model.Post;
import ru.netology.model.PostDto;
import ru.netology.service.PostService;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
  private final PostService service;

  private PostDto toDto(Post post) {
    return new PostDto(post.getId(), post.getContent());
  }

  private Post fromDto(PostDto dto) {
    return new Post(dto.getId(), dto.getContent());
  }


  public PostController(PostService service) {
    this.service = service;
  }

  @GetMapping
  public List<PostDto> all() {
    return service.all()
            .stream()
            .map(this::toDto)
            .toList();
  }

  @GetMapping("/{id}")
  public PostDto getById(@PathVariable long id) {
    return toDto(service.getById(id));
  }

  @PostMapping
  public PostDto save(@RequestBody PostDto dto) {
    var saved = service.save(fromDto(dto));
    return toDto(saved);
  }

  @DeleteMapping("/{id}")
  public void removeById(@PathVariable long id) {
    service.removeById(id);
  }
}
