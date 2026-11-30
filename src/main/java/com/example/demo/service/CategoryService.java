package com.example.demo.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.CategoryForm;
import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /** Tim kiem + phan trang. Neu trang yeu cau vuot qua trang cuoi thi lay trang cuoi. */
    public Page<Category> search(String keyword, int page, int size) {
        String kw = keyword == null ? "" : keyword.trim();
        Sort sort = Sort.by(Sort.Direction.DESC, "id");
        Pageable pageable = PageRequest.of(Math.max(page, 0), size, sort);
        Page<Category> result = query(kw, pageable);
        if (result.getTotalPages() > 0 && pageable.getPageNumber() >= result.getTotalPages()) {
            result = query(kw, PageRequest.of(result.getTotalPages() - 1, size, sort));
        }
        return result;
    }

    private Page<Category> query(String kw, Pageable pageable) {
        return kw.isEmpty() ? categoryRepository.findAll(pageable) : categoryRepository.search(kw, pageable);
    }

    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    }

    public boolean nameTaken(String name, Long excludeId) {
        String n = name.trim();
        return excludeId == null
                ? categoryRepository.existsByNameIgnoreCase(n)
                : categoryRepository.existsByNameIgnoreCaseAndIdNot(n, excludeId);
    }

    @Transactional
    public Category create(CategoryForm form) {
        Category c = new Category();
        fill(c, form);
        return categoryRepository.save(c);
    }

    /** Tra ve false neu khong tim thay danh muc. */
    @Transactional
    public boolean update(CategoryForm form) {
        return categoryRepository.findById(form.getId()).map(c -> {
            fill(c, form);
            categoryRepository.save(c);
            return true;
        }).orElse(false);
    }

    @Transactional
    public boolean delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            return false;
        }
        categoryRepository.deleteById(id);
        return true;
    }

    private void fill(Category c, CategoryForm form) {
        c.setName(form.getName().trim());
        String d = form.getDescription();
        c.setDescription(d == null || d.isBlank() ? null : d.trim());
    }
}
