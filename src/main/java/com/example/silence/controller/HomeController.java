package com.example.silence.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
public class HomeController {
    
    private static final String[] HEALING_QUOTES = {
        "生活就像海洋，只有意志坚强的人才能到达彼岸。",
        "每一个不曾起舞的日子，都是对生命的辜负。",
        "世界上只有一种真正的英雄主义，那就是认清生活的真相后依然热爱生活。",
        "你要做一个不动声色的大人了，不准情绪化，不准偷偷想念，不准回头看。",
        "愿你在被打击时，记起你的珍贵，抵抗恶意。",
        "生活不是等待暴风雨过去，而是要学会在雨中跳舞。",
        "人生没有白走的路，每一步都算数。"
    };
    
    private static final String[] NATURE_IMAGES = {
        "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=1200",
        "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=1200",
        "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?w=1200",
        "https://images.unsplash.com/photo-1472214103451-9374bd1c798e?w=1200",
        "https://images.unsplash.com/photo-1469474968028-56623f02e42e?w=1200",
        "https://images.unsplash.com/photo-1426604966848-d7adac402bff?w=1200",
        "https://images.unsplash.com/photo-1501594907352-04cda38ebc29?w=1200"
    };
    
    @GetMapping("/")
    public String redirectToHome() {
        return "redirect:/home";
    }
    
    @GetMapping("/home")
    public String showHomePage(HttpSession session, Model model) {
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        
        // 根据日期选择每日图片和文字
        int dayOfYear = LocalDate.now().getDayOfYear();
        String dailyImage = NATURE_IMAGES[dayOfYear % NATURE_IMAGES.length];
        String dailyQuote = HEALING_QUOTES[dayOfYear % HEALING_QUOTES.length];
        
        model.addAttribute("username", username);
        model.addAttribute("dailyImage", dailyImage);
        model.addAttribute("dailyQuote", dailyQuote);
        model.addAttribute("currentDate", LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy年MM月dd日")));
        
        return "home";
    }
}
