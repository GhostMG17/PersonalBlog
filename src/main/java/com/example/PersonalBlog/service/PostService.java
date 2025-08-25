package com.example.PersonalBlog.service;

import com.example.PersonalBlog.model.Post;
import com.example.PersonalBlog.model.User;
import com.example.PersonalBlog.repository.PostRepository;
import com.example.PersonalBlog.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    // Создать пост для пользователя
    public Post createPost(String username, Post post) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        post.setUser(user);
        return postRepository.save(post);
    }

    // Получить все посты
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    // Получить все посты конкретного пользователя
    public List<Post> getPostsByUser(String username) {
        return postRepository.findAllByUserUsername(username);
    }

    // Удалить пост
    public void deletePost(Long postId) {
        postRepository.deleteById(postId);
    }
}
