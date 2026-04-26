package com.mistakelogger.service;

import com.mistakelogger.entity.User;
import com.mistakelogger.repository.UserRepository;
import com.mistakelogger.security.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repo;
    private final JwtUtil jwt;

    public AuthService(UserRepository repo, JwtUtil jwt) {
        this.repo = repo;
        this.jwt = jwt;
    }

    // 📝 Signup
    public String signup(User user) {

        if (user.getEmail() == null || user.getEmail().isBlank()
                || user.getPassword() == null || user.getPassword().isBlank()) {
            throw new RuntimeException("Email and password required!");
        }

        if (repo.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists!");
        }

        repo.save(user);

        return "Signup successful";
    }

    // 🔐 Login
    public String login(User user) {

        User existing = repo.findByEmail(user.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!existing.getPassword().equals(user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwt.generateToken(user.getEmail());
    }
}