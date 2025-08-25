package com.example.PersonalBlog.controller;

import com.example.PersonalBlog.model.Post;
import com.example.PersonalBlog.service.PostService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    // Создание поста (для авторизованных пользователей)
    @PostMapping
    public Post createPost(@RequestBody Post post, Authentication authentication) {
        return postService.createPost(authentication.getName(), post);
    }

//    // Получить все посты (публично)
//    @GetMapping
//    public List<Post> getAllPosts() {
//        return postService.getAllPosts();
//    }

    // Получить посты текущего пользователя
    @GetMapping("/me")
    public List<Post> getMyPosts(Authentication authentication) {
        return postService.getPostsByUser(authentication.getName());
    }

    // Удаление поста (можно ограничить, если хочешь, чтобы только автор удалял)
    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id) {
        postService.deletePost(id);
    }
}
