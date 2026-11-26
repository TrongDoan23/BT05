package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.dto.RegisterForm;
import com.example.demo.dto.SessionUser;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class AuthController {

    public static final String SESSION_USER = "currentUser";

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // ---------- Dang ky ----------
    @GetMapping("/register")
    public String registerForm(HttpSession session, Model model) {
        if (session.getAttribute(SESSION_USER) != null) {
            return "redirect:/";
        }
        model.addAttribute("registerForm", new RegisterForm());
        return "web/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registerForm") RegisterForm form,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {

        if (!result.hasFieldErrors("username") && userService.usernameExists(form.getUsername().trim())) {
            result.rejectValue("username", "duplicate", "Tên đăng nhập đã tồn tại");
        }
        if (!result.hasFieldErrors("email") && userService.emailExists(form.getEmail().trim().toLowerCase())) {
            result.rejectValue("email", "duplicate", "Email đã được sử dụng");
        }
        if (!result.hasFieldErrors("password") && !result.hasFieldErrors("confirmPassword")
                && !form.getPassword().equals(form.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "mismatch", "Mật khẩu nhập lại không khớp");
        }

        if (result.hasErrors()) {
            return "web/register";
        }

        userService.register(form);
        redirectAttributes.addFlashAttribute("success", "Đăng ký thành công! Hãy đăng nhập.");
        return "redirect:/login";
    }

    // ---------- Dang nhap ----------
    @GetMapping("/login")
    public String loginForm(HttpSession session) {
        if (session.getAttribute(SESSION_USER) != null) {
            return "redirect:/";
        }
        return "web/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        HttpServletRequest request,
                        Model model) {

        var found = userService.authenticate(username, password);

        if (found.isEmpty()) {
            model.addAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng");
            model.addAttribute("username", username);
            return "web/login";
        }

        User user = found.get();
        if (!user.isActive()) {
            model.addAttribute("error", "Tài khoản đã bị khóa");
            model.addAttribute("username", username);
            return "web/login";
        }

        HttpSession session = request.getSession(true);
        request.changeSessionId(); // chong session fixation
        session.setAttribute(SESSION_USER,
                new SessionUser(user.getId(), user.getUsername(), user.getFullname(), user.getRole()));
        return User.ROLE_ADMIN.equals(user.getRole()) ? "redirect:/admin/home" : "redirect:/";
    }

    // ---------- Dang xuat ----------
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }
}
