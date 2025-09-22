package com.library;

import java.time.LocalDate;

public class User {
    private String name;
    private String email;
    private String role;
    private LocalDate joinDate;
    
    // Constructor
    public User(String name, String email, String role, LocalDate joinDate) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.joinDate = joinDate;
    }
    
    // Getters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public LocalDate getJoinDate() { return joinDate; }
}