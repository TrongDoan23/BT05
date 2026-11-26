package com.example.demo.config;

import org.springframework.web.servlet.HandlerInterceptor;

import com.example.demo.controller.AuthController;
import com.example.demo.dto.SessionUser;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/** Chi cho ADMIN vao /admin/** ; chua dang nhap thi chuyen ve /login. */
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        HttpSession session = request.getSession(false);
        SessionUser user = session == null ? null : (SessionUser) session.getAttribute(AuthController.SESSION_USER);

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }
        if (!user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/");
            return false;
        }
        return true;
    }
}
