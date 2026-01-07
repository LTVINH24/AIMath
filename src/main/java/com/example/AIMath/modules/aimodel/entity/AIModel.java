package com.example.AIMath.modules.aimodel.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "ai_models")
public class AIModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "model_key", nullable = false)
    String modelKey;

    @Column(name = "model_name", nullable = false)
    String modelName;

    @Column(name = "provider", nullable = false)
    String provider;

    @Column(name = "description", nullable = false)
    String description;

    @Column(name = "is_active", nullable = false)
    boolean isActive;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;
}
