package com.example.myschool.DTO;

import com.example.myschool.enums.Role;

// package com.example.myschool.dto;
public class AuthResponse {
    private String token;
    private Role role;
    private Long id;


    public AuthResponse(String token, Role role, Long id) {
        this.token = token;
        this.role = role;
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}