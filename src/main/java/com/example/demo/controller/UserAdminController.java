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

import com.example.demo.dto.SessionUser;
import com.example.demo.dto.UserForm;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import com.example.demo.util.PagingUtil;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/users")
public class UserAdminController {

    private static final int PAGE_SIZE = 5;
    private static final String BASE_URL = "/admin/users";

    private final UserService userService;

    public UserAdminController(UserService userService) {
        this.userService = userService;
    }

    private SessionUser currentUser(HttpSession session) {
        return (SessionUser) session.getAttribute(AuthController.SESSION_USER);
    }

    // ---------- Danh sach + tim kiem + phan trang ----------
    @GetMapping
    public String list(@RequestParam(defaultValue = "") String keyword,
                       @RequestParam(defaultValue = "0") int page,
                       HttpSession session,
                       Model model) {
        Page<User> result = userService.search(keyword, page, PAGE_SIZE);
        model.addAttribute("users", result.getContent());
        model.addAttribute("currentUserId", currentUser(session).getId());
        PagingUtil.addAttributes(model, result, keyword.trim(), PAGE_SIZE, BASE_URL);
        return "admin/user/list";
    }

    // ---------- Them ----------
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("userForm", new UserForm());
        return "admin/user/form";
    }

    // ---------- Sua ----------
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model, RedirectAttributes ra) {
        var found = userService.findById(id);
        if (found.isEmpty()) {
            ra.addFlashAttribute("error", "Không tìm thấy người dùng");
            return "redirect:/admin/users";
        }
        User u = found.get();
        UserForm form = new UserForm();
        form.setId(u.getId());
        form.setUsername(u.getUsername());
        form.setFullname(u.getFullname());
        form.setEmail(u.getEmail());
        form.setPhone(u.getPhone());
        form.setRole(u.getRole());
        form.setActive(u.isActive());
        model.addAttribute("userForm", form);
        return "admin/user/form";
    }

    // ---------- Luu (them moi hoac cap nhat) ----------
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("userForm") UserForm form,
                       BindingResult result,
                       HttpSession session,
                       RedirectAttributes ra) {

        boolean editing = form.getId() != null;
        String pw = form.getPassword();
        boolean pwBlank = pw == null || pw.isBlank();

        // Mat khau
        if (!editing && pwBlank) {
            result.rejectValue("password", "required", "Mật khẩu không được để trống");
        } else if (!pwBlank && (pw.length() < 6 || pw.length() > 50)) {
            result.rejectValue("password", "size", "Mật khẩu từ 6 đến 50 ký tự");
        }

        // Trung username (chi khi them moi) / email
        if (!editing && !result.hasFieldErrors("username")
                && userService.usernameExists(form.getUsername().trim())) {
            result.rejectValue("username", "duplicate", "Tên đăng nhập đã tồn tại");
        }
        if (!result.hasFieldErrors("email") && userService.emailTaken(form.getEmail(), form.getId())) {
            result.rejectValue("email", "duplicate", "Email đã được sử dụng");
        }

        // Vai tro hop le
        if (!User.ROLE_ADMIN.equals(form.getRole()) && !User.ROLE_USER.equals(form.getRole())) {
            result.rejectValue("role", "invalid", "Vai trò không hợp lệ");
        }

        // Khong cho admin tu ha quyen / tu khoa chinh minh
        SessionUser me = currentUser(session);
        boolean editingSelf = editing && me != null && me.getId().equals(form.getId());
        if (editingSelf && !result.hasFieldErrors("role") && !User.ROLE_ADMIN.equals(form.getRole())) {
            result.rejectValue("role", "self", "Không thể tự hạ quyền của chính mình");
        }
        if (editingSelf && !form.isActive()) {
            result.rejectValue("active", "self", "Không thể tự khóa tài khoản của chính mình");
        }

        if (result.hasErrors()) {
            return "admin/user/form";
        }

        if (!editing) {
            userService.create(form);
            ra.addFlashAttribute("success", "Thêm người dùng thành công");
        } else {
            var updated = userService.update(form);
            if (updated.isPresent()) {
                if (editingSelf) { // cap nhat lai thong tin trong session
                    User u = updated.get();
                    session.setAttribute(AuthController.SESSION_USER,
                            new SessionUser(u.getId(), u.getUsername(), u.getFullname(), u.getRole()));
                }
                ra.addFlashAttribute("success", "Cập nhật người dùng thành công");
            } else {
                ra.addFlashAttribute("error", "Không tìm thấy người dùng");
            }
        }
        return "redirect:/admin/users";
    }

    // ---------- Xoa ----------
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         @RequestParam(defaultValue = "") String keyword,
                         @RequestParam(defaultValue = "0") int page,
                         HttpSession session,
                         RedirectAttributes ra) {
        SessionUser me = currentUser(session);
        if (me != null && me.getId().equals(id)) {
            ra.addFlashAttribute("error", "Không thể xóa chính tài khoản đang đăng nhập");
        } else if (userService.delete(id)) {
            ra.addFlashAttribute("success", "Đã xóa người dùng");
        } else {
            ra.addFlashAttribute("error", "Không tìm thấy người dùng");
        }
        ra.addAttribute("keyword", keyword);
        ra.addAttribute("page", page);
        return "redirect:/admin/users";
    }
}
