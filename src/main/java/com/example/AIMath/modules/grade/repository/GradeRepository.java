package com.example.AIMath.modules.grade.repository;

import com.example.AIMath.modules.grade.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GradeRepository extends JpaRepository<Grade, Long> {
    Optional<Grade> findByCode(String code);
    boolean existsByCode(String code);
}
