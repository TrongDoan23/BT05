package com.example.demo.dto;

import java.io.Serializable;

/** Thong tin nguoi dung luu trong session (khong chua mat khau). */
public class SessionUser implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Long id;
    private final String username;
    private final String fullname;
    private final String role;

    public SessionUser(Long id, String username, String fullname, String role) {
        this.id = id;
        this.username = username;
        this.fullname = fullname;
        this.role = role;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getFullname() { return fullname; }
    public String getRole() { return role; }
    public boolean isAdmin() { return "ADMIN".equals(role); }
}
