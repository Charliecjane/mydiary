package com.example.silence.controller;

import com.example.silence.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/preferences")
public class UserPreferenceController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public ResponseEntity<?> getUserPreferences(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return ResponseEntity.status(401).body("未登录");
        }
        
        String preferences = userService.getUserPreferences(userId);
        Map<String, Object> response = new HashMap<>();
        response.put("preferences", preferences);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<?> updateUserPreferences(@RequestBody String preferences, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return ResponseEntity.status(401).body("未登录");
        }
        
        try {
            userService.updateUserPreferences(userId, preferences);
            session.setAttribute("preferences", preferences);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "偏好设置保存成功");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("保存失败：" + e.getMessage());
        }
    }
}
