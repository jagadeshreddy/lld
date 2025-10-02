package org.design.moviebookingsystem;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class User {
    private String userId;
    private String name;
    private String email;
    private String phoneNumber;
    private LocalDateTime createdAt;

    public User(String userId, String name, String email, String phoneNumber, LocalDateTime createdAt) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.createdAt = createdAt;
    }
}
