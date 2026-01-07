package com.example.AIMath.modules.aimodel.repository;

import com.example.AIMath.modules.aimodel.entity.AIModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AIModelRepository extends JpaRepository<AIModel, Long> {
    List<AIModel> findAllByActiveTrue();
}
