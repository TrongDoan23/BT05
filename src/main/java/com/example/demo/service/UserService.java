package com.example.demo.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.RegisterForm;
import com.example.demo.dto.UserForm;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ================= Dang ky / dang nhap =================

    public boolean usernameExists(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    @Transactional
    public User register(RegisterForm form) {
        User user = new User();
        user.setUsername(form.getUsername().trim());
        user.setFullname(form.getFullname().trim());
        user.setEmail(form.getEmail().trim().toLowerCase());
        user.setPhone(form.getPhone() == null || form.getPhone().isBlank() ? null : form.getPhone().trim());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setRole(User.ROLE_USER);
        user.setActive(true);
        return userRepository.save(user);
    }

    /** Dang nhap bang username hoac email. Tra ve rong neu sai thong tin. */
    public Optional<User> authenticate(String usernameOrEmail, String rawPassword) {
        if (usernameOrEmail == null || rawPassword == null) {
            return Optional.empty();
        }
        String key = usernameOrEmail.trim();
        return userRepository.findByUsernameOrEmail(key, key.toLowerCase())
                .filter(u -> passwordEncoder.matches(rawPassword, u.getPassword()));
    }

    // ================= CRUD (admin) =================

    /** Tim kiem (username / ho ten / email) + phan trang. */
    public Page<User> search(String keyword, int page, int size) {
        String kw = keyword == null ? "" : keyword.trim();
        Sort sort = Sort.by(Sort.Direction.DESC, "id");
        Pageable pageable = PageRequest.of(Math.max(page, 0), size, sort);
        Page<User> result = query(kw, pageable);
        if (result.getTotalPages() > 0 && pageable.getPageNumber() >= result.getTotalPages()) {
            result = query(kw, PageRequest.of(result.getTotalPages() - 1, size, sort));
        }
        return result;
    }

    private Page<User> query(String kw, Pageable pageable) {
        return kw.isEmpty() ? userRepository.findAll(pageable) : userRepository.search(kw, pageable);
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public boolean emailTaken(String email, Long excludeId) {
        String e = email.trim().toLowerCase();
        return excludeId == null ? userRepository.existsByEmail(e) : userRepository.existsByEmailAndIdNot(e, excludeId);
    }

    @Transactional
    public User create(UserForm form) {
        User u = new User();
        u.setUsername(form.getUsername().trim());
        u.setPassword(passwordEncoder.encode(form.getPassword()));
        fill(u, form);
        return userRepository.save(u);
    }

    /** Khong doi username. Mat khau de trong = giu nguyen. */
    @Transactional
    public Optional<User> update(UserForm form) {
        return userRepository.findById(form.getId()).map(u -> {
            fill(u, form);
            if (form.getPassword() != null && !form.getPassword().isBlank()) {
                u.setPassword(passwordEncoder.encode(form.getPassword()));
            }
            return userRepository.save(u);
        });
    }

    @Transactional
    public boolean delete(Long id) {
        if (!userRepository.existsById(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

    private void fill(User u, UserForm form) {
        u.setFullname(form.getFullname().trim());
        u.setEmail(form.getEmail().trim().toLowerCase());
        u.setPhone(form.getPhone() == null || form.getPhone().isBlank() ? null : form.getPhone().trim());
        u.setRole(form.getRole());
        u.setActive(form.isActive());
    }
}
