package com.example.AIMath.modules.chapter.entity;

import com.example.AIMath.modules.grade.entity.Grade;
import com.example.AIMath.modules.lesson.entity.Lesson;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "chapters")
public class Chapter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    // Many chapters belong to 1 grade
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grade_id", nullable = false)
    Grade grade;

    @Builder.Default
    @Column(name = "semester", nullable = false)
    String semester = "1";

    @Column(name = "name", nullable = false)
    String name;

    @Column(columnDefinition = "TEXT")
    String description;

    @Column(name = "display_order")
    Integer displayOrder;

    @Column(name = "is_active")
    Boolean isActive = true;

    @Column(name = "thumbnail_url")
    String thumbnailUrl;

    @Column(name = "estimated_hours")
    BigDecimal estimatedHours;

    @OneToMany(mappedBy = "chapter", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Lesson> lessons;
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    Instant updatedAt;
}
