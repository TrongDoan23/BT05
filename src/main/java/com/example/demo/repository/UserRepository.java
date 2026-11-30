package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsernameOrEmail(String username, String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    @Query("select u from User u where lower(u.username) like lower(concat('%', :kw, '%')) "
            + "or lower(u.fullname) like lower(concat('%', :kw, '%')) "
            + "or lower(u.email) like lower(concat('%', :kw, '%'))")
    Page<User> search(@Param("kw") String keyword, Pageable pageable);
}
