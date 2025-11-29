package com.example.AIMath.modules.lesson.entity;

import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.grade.entity.Grade;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "lessons")
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "description", columnDefinition = "TEXT")
    String description;

    @Column(name = "display_order")
    Integer displayOrder;

    @Column(name = "thumbnail_url")
    String thumbnailUrl;


    @Builder.Default
    @Column(name = "is_active", nullable = false)
    Boolean isActive = true;

    // Many lessons belong to 1 chapter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chapter_id", nullable = false)
    Chapter chapter;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    private java.time.LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    private java.time.LocalDateTime updatedAt;
}
