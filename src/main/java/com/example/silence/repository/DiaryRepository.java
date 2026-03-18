package com.example.silence.repository;

import com.example.silence.entity.Diary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DiaryRepository extends JpaRepository<Diary, Long> {
    
    List<Diary> findByUserIdOrderByDiaryDateDesc(Long userId);
    
    Optional<Diary> findByUserIdAndId(Long userId, Long id);
    
    List<Diary> findByUserIdAndDiaryDateBetweenOrderByDiaryDateDesc(
        Long userId, LocalDateTime startDate, LocalDateTime endDate);
    
    long countByUserId(Long userId);
}
