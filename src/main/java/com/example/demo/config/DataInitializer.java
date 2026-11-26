package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

/** Tao san tai khoan admin (admin / admin123) neu chua co - dung cho phan CRUD admin sau nay. */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(UserRepository userRepository, PasswordEncoder encoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setFullname("Quản trị viên");
                admin.setEmail("admin@example.com");
                admin.setRole(User.ROLE_ADMIN);
                admin.setActive(true);
                userRepository.save(admin);
            }
        };
    }
}
