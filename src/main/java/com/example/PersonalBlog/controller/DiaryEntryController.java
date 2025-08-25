package com.example.PersonalBlog.controller;

import com.example.PersonalBlog.model.DiaryEntry;
import com.example.PersonalBlog.repository.DiaryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diary")
public class DiaryEntryController {

    private final DiaryRepository diaryEntryRepository;

    public DiaryEntryController(DiaryRepository diaryEntryRepository) {
        this.diaryEntryRepository = diaryEntryRepository;
    }

    @PostMapping
    public DiaryEntry createDiaryEntry(@RequestBody DiaryEntry entry) {
        return diaryEntryRepository.save(entry);
    }

    @GetMapping
    public List<DiaryEntry> getAllDiaryEntries() {
        return diaryEntryRepository.findAll();
    }
}
