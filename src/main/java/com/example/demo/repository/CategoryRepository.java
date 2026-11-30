package com.example.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query("select c from Category c where lower(c.name) like lower(concat('%', :kw, '%')) "
            + "or lower(c.description) like lower(concat('%', :kw, '%'))")
    Page<Category> search(@Param("kw") String keyword, Pageable pageable);

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
}
