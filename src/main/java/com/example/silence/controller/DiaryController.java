package com.example.silence.controller;

import com.example.silence.entity.Diary;
import com.example.silence.service.DiaryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/diary")
public class DiaryController {
    
    @Autowired
    private DiaryService diaryService;
    
    @GetMapping
    public String showDiaryPage(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        String username = (String) session.getAttribute("username");
        
        if (userId == null) {
            return "redirect:/login";
        }
        
        List<Diary> diaries = diaryService.getUserDiaries(userId);
        long diaryCount = diaryService.getUserDiaryCount(userId);
        
        model.addAttribute("username", username);
        model.addAttribute("diaries", diaries);
        model.addAttribute("diaryCount", diaryCount);
        
        return "diary";
    }
    
    @PostMapping("/save")
    @ResponseBody
    public ResponseEntity<?> saveDiary(@RequestBody Map<String, String> request, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        
        if (userId == null) {
            return ResponseEntity.status(401).body(Map.of("success", false, "message", "未登录"));
        }
        
        try {
            String content = request.get("content");
            String mood = request.get("mood");
            String weather = request.get("weather");
            
            Diary diary = diaryService.createDiary(userId, content, mood, weather);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "保存成功");
            response.put("diaryId", diary.getId());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("success", false, "message", "保存失败：" + e.getMessage()));
        }
    }
    
    @PutMapping("/update/{id}")
    @ResponseBody
    public ResponseEntity<?> updateDiary(@PathVariable Long id, 
                                        @RequestBody Map<String, String> request, 
                                        HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        
        if (userId == null) {
            return ResponseEntity.status(401).body(Map.of("success", false, "message", "未登录"));
        }
        
        try {
            String content = request.get("content");
            String mood = request.get("mood");
            String weather = request.get("weather");
            
            diaryService.updateDiary(userId, id, content, mood, weather);
            
            return ResponseEntity.ok(Map.of("success", true, "message", "更新成功"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("success", false, "message", "更新失败：" + e.getMessage()));
        }
    }
    
    @DeleteMapping("/delete/{id}")
    @ResponseBody
    public ResponseEntity<?> deleteDiary(@PathVariable Long id, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        
        if (userId == null) {
            return ResponseEntity.status(401).body(Map.of("success", false, "message", "未登录"));
        }
        
        try {
            diaryService.deleteDiary(userId, id);
            return ResponseEntity.ok(Map.of("success", true, "message", "删除成功"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("success", false, "message", "删除失败：" + e.getMessage()));
        }
    }
    
    @GetMapping("/list")
    @ResponseBody
    public ResponseEntity<?> getDiaryList(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        
        if (userId == null) {
            return ResponseEntity.status(401).body(Map.of("success", false, "message", "未登录"));
        }
        
        List<Diary> diaries = diaryService.getUserDiaries(userId);
        return ResponseEntity.ok(Map.of("success", true, "diaries", diaries));
    }
}
