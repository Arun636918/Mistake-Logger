package com.mistakelogger.entity;

import jakarta.persistence.*;

@Entity
public class Mistake {

    @Id
    @GeneratedValue
    private Long id;

    private String title;
    private String description;
    private String category;

    // 🔥 important
    private String userEmail;

    // getters & setters
    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
}