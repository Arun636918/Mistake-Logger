package com.mistakelogger.controller;

import com.mistakelogger.entity.Mistake;
import com.mistakelogger.security.JwtUtil;
import com.mistakelogger.service.MistakeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mistakes")
@CrossOrigin
public class MistakeController {

    private final MistakeService service;
    private final JwtUtil jwt;

    public MistakeController(MistakeService service, JwtUtil jwt) {
        this.service = service;
        this.jwt = jwt;
    }

    // ➕ Save
    @PostMapping
    public Mistake add(@RequestBody Mistake m,
                       @RequestHeader("Authorization") String token) {

        String email = jwt.extractEmail(token);
        m.setUserEmail(email);

        return service.save(m);
    }

    // 📋 Get user data only
    @GetMapping
    public List<Mistake> getAll(@RequestHeader("Authorization") String token) {

        String email = jwt.extractEmail(token);
        return service.getByUser(email);
    }

    // ✏️ Update
    @PutMapping("/{id}")
    public Mistake update(@PathVariable Long id,
                          @RequestBody Mistake m) {

        Mistake existing = service.getById(id);

        existing.setTitle(m.getTitle());
        existing.setDescription(m.getDescription());
        existing.setCategory(m.getCategory());

        return service.save(existing);
    }

    // 🗑️ Delete
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}