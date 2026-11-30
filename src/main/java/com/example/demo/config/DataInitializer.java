package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.entity.Category;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.UserRepository;

/**
 * Tao san du lieu mau:
 *  - tai khoan admin (admin / admin123) neu chua co
 *  - 12 danh muc mau neu bang categories dang trong (de thay duoc phan trang)
 *  - 7 nguoi dung mau (user01..user07 / 123456) neu he thong moi co 1 tai khoan
 */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               CategoryRepository categoryRepository,
                               PasswordEncoder encoder) {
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

            if (categoryRepository.count() == 0) {
                String[] names = {"Điện thoại", "Máy tính xách tay", "Máy tính bảng", "Đồng hồ thông minh",
                        "Tai nghe", "Loa", "Máy ảnh", "Tivi", "Tủ lạnh", "Máy giặt", "Phụ kiện", "Đồ gia dụng"};
                for (String n : names) {
                    Category c = new Category();
                    c.setName(n);
                    c.setDescription("Danh mục " + n.toLowerCase());
                    categoryRepository.save(c);
                }
            }

            if (userRepository.count() <= 1) {
                for (int i = 1; i <= 7; i++) {
                    User u = new User();
                    String no = String.format("%02d", i);
                    u.setUsername("user" + no);
                    u.setPassword(encoder.encode("123456"));
                    u.setFullname("Người dùng " + no);
                    u.setEmail("user" + no + "@example.com");
                    u.setRole(User.ROLE_USER);
                    u.setActive(true);
                    userRepository.save(u);
                }
            }
        };
    }
}
