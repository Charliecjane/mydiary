package com.example.silence.config;

import com.example.silence.entity.User;
import com.example.silence.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ADMIN");
            admin.setIsEnabled(true);
            userRepository.save(admin);
            
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole("USER");
            user.setIsEnabled(true);
            userRepository.save(user);
            
            User test = new User();
            test.setUsername("test");
            test.setPassword(passwordEncoder.encode("test123"));
            test.setRole("USER");
            test.setIsEnabled(true);
            userRepository.save(test);
            
            System.out.println("初始化测试用户数据完成");
        }
    }
}
