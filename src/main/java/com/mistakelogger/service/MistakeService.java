package com.mistakelogger.service;

import com.mistakelogger.entity.Mistake;
import com.mistakelogger.repository.MistakeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MistakeService {

    private final MistakeRepository repo;

    public MistakeService(MistakeRepository repo) {
        this.repo = repo;
    }

    public Mistake save(Mistake m) {
        return repo.save(m);
    }

    public List<Mistake> getByUser(String email) {
        return repo.findByUserEmail(email);
    }

    public Mistake getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}