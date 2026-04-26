package com.mistakelogger.repository;

import com.mistakelogger.entity.Mistake;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MistakeRepository extends JpaRepository<Mistake, Long> {

    // 🔥 filter by user
    List<Mistake> findByUserEmail(String userEmail);
}