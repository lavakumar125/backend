package com.antigravity.leavemanagement.config;

import com.antigravity.leavemanagement.entity.User;
import com.antigravity.leavemanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(new User("Admin User", "admin@lms.com", "admin123", "ADMIN"));
                userRepository.save(new User("Staff Member", "employee@lms.com", "emp123", "EMPLOYEE"));
                userRepository.save(new User("Employee One", "user@lms.com", "user123", "EMPLOYEE"));
            }
        };
    }
}
