package com.example.demo.util;

import org.springframework.data.domain.Page;
import org.springframework.ui.Model;

/** Dua cac thuoc tinh phan trang vao model cho commons/pagination.jsp. */
public final class PagingUtil {

    private PagingUtil() {
    }

    public static void addAttributes(Model model, Page<?> page, String keyword, int size, String baseUrl) {
        int total = page.getTotalPages();
        int current = page.getNumber();
        model.addAttribute("currentPage", current);
        model.addAttribute("totalPages", total);
        model.addAttribute("totalElements", page.getTotalElements());
        model.addAttribute("startPage", Math.max(0, current - 2));
        model.addAttribute("endPage", Math.max(0, Math.min(total - 1, current + 2)));
        model.addAttribute("size", size);
        model.addAttribute("keyword", keyword);
        model.addAttribute("baseUrl", baseUrl);
    }
}
