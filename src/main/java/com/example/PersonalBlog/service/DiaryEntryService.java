package com.example.PersonalBlog.service;


import com.example.PersonalBlog.model.DiaryEntry;
import com.example.PersonalBlog.repository.DiaryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DiaryEntryService {
    private final DiaryRepository diaryEntryRepository;

    public DiaryEntryService(DiaryRepository diaryEntryRepository) {
        this.diaryEntryRepository = diaryEntryRepository;
    }

    public List<DiaryEntry> getAllEntries() {
        return diaryEntryRepository.findAll();
    }

    public Optional<DiaryEntry> getEntryById(Long id) {
        return diaryEntryRepository.findById(id);
    }

    public DiaryEntry createEntry(DiaryEntry entry) {
        return diaryEntryRepository.save(entry);
    }

    public void deleteEntry(Long id) {
        diaryEntryRepository.deleteById(id);
    }
}
