package com.example.PersonalBlog.repository;

import com.example.PersonalBlog.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findAllByUserUsername(String username);
}

