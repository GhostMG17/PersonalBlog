package com.example.PersonalBlog.repository;

import com.example.PersonalBlog.model.DiaryEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiaryRepository extends JpaRepository<DiaryEntry, Long> {
}
