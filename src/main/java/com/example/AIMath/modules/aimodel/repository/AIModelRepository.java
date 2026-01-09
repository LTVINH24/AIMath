package com.example.AIMath.modules.aimodel.repository;

import com.example.AIMath.modules.aimodel.entity.AIModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public interface AIModelRepository extends JpaRepository<AIModel, Long> {
    List<AIModel> findAllByActiveTrue();
    Optional<AIModel> findByModelKey(String modelKey);
    boolean existsByModelKeyAndActiveTrue(String modelKey);
}
