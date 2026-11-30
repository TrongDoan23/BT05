package com.example.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.dto.CategoryForm;
import com.example.demo.entity.Category;
import com.example.demo.service.CategoryService;
import com.example.demo.util.PagingUtil;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/categories")
public class CategoryAdminController {

    private static final int PAGE_SIZE = 5;
    private static final String BASE_URL = "/admin/categories";

    private final CategoryService categoryService;

    public CategoryAdminController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // ---------- Danh sach + tim kiem + phan trang ----------
    @GetMapping
    public String list(@RequestParam(defaultValue = "") String keyword,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {
        Page<Category> result = categoryService.search(keyword, page, PAGE_SIZE);
        model.addAttribute("categories", result.getContent());
        PagingUtil.addAttributes(model, result, keyword.trim(), PAGE_SIZE, BASE_URL);
        return "admin/category/list";
    }

    // ---------- Them ----------
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("categoryForm", new CategoryForm());
        return "admin/category/form";
    }

    // ---------- Sua ----------
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model, RedirectAttributes ra) {
        var found = categoryService.findById(id);
        if (found.isEmpty()) {
            ra.addFlashAttribute("error", "Không tìm thấy danh mục");
            return "redirect:/admin/categories";
        }
        Category c = found.get();
        CategoryForm form = new CategoryForm();
        form.setId(c.getId());
        form.setName(c.getName());
        form.setDescription(c.getDescription());
        model.addAttribute("categoryForm", form);
        return "admin/category/form";
    }

    // ---------- Luu (them moi hoac cap nhat) ----------
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("categoryForm") CategoryForm form,
                       BindingResult result,
                       RedirectAttributes ra) {

        if (!result.hasFieldErrors("name") && categoryService.nameTaken(form.getName(), form.getId())) {
            result.rejectValue("name", "duplicate", "Tên danh mục đã tồn tại");
        }
        if (result.hasErrors()) {
            return "admin/category/form";
        }

        if (form.getId() == null) {
            categoryService.create(form);
            ra.addFlashAttribute("success", "Thêm danh mục thành công");
        } else if (categoryService.update(form)) {
            ra.addFlashAttribute("success", "Cập nhật danh mục thành công");
        } else {
            ra.addFlashAttribute("error", "Không tìm thấy danh mục");
        }
        return "redirect:/admin/categories";
    }

    // ---------- Xoa ----------
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         @RequestParam(defaultValue = "") String keyword,
                         @RequestParam(defaultValue = "0") int page,
                         RedirectAttributes ra) {
        if (categoryService.delete(id)) {
            ra.addFlashAttribute("success", "Đã xóa danh mục");
        } else {
            ra.addFlashAttribute("error", "Không tìm thấy danh mục");
        }
        ra.addAttribute("keyword", keyword);
        ra.addAttribute("page", page);
        return "redirect:/admin/categories";
    }
}
