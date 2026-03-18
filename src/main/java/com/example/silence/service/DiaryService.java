package com.example.silence.service;

import com.example.silence.entity.Diary;
import com.example.silence.repository.DiaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DiaryService {
    
    @Autowired
    private DiaryRepository diaryRepository;
    
    @Transactional
    public Diary createDiary(Long userId, String content, String mood, String weather) {
        Diary diary = new Diary();
        diary.setUserId(userId);
        diary.setContent(content);
        diary.setMood(mood);
        diary.setWeather(weather);
        diary.setDiaryDate(LocalDateTime.now());
        return diaryRepository.save(diary);
    }
    
    @Transactional
    public Diary updateDiary(Long userId, Long diaryId, String content, String mood, String weather) {
        Optional<Diary> diaryOptional = diaryRepository.findByUserIdAndId(userId, diaryId);
        if (diaryOptional.isPresent()) {
            Diary diary = diaryOptional.get();
            diary.setContent(content);
            diary.setMood(mood);
            diary.setWeather(weather);
            return diaryRepository.save(diary);
        }
        throw new RuntimeException("日记不存在");
    }
    
    public List<Diary> getUserDiaries(Long userId) {
        return diaryRepository.findByUserIdOrderByDiaryDateDesc(userId);
    }
    
    public Optional<Diary> getDiaryById(Long userId, Long diaryId) {
        return diaryRepository.findByUserIdAndId(userId, diaryId);
    }
    
    @Transactional
    public void deleteDiary(Long userId, Long diaryId) {
        Optional<Diary> diaryOptional = diaryRepository.findByUserIdAndId(userId, diaryId);
        if (diaryOptional.isPresent()) {
            diaryRepository.delete(diaryOptional.get());
        } else {
            throw new RuntimeException("日记不存在");
        }
    }
    
    public long getUserDiaryCount(Long userId) {
        return diaryRepository.countByUserId(userId);
    }
    
    public List<Diary> getDiariesByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        return diaryRepository.findByUserIdAndDiaryDateBetweenOrderByDiaryDateDesc(userId, startDate, endDate);
    }
}
