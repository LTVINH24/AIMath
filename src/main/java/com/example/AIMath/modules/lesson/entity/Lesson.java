package com.example.AIMath.modules.lesson.entity;

import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.grade.entity.Grade;
import com.example.AIMath.modules.lessoncontent.entity.LessonContent;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.List;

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

    @OneToMany(mappedBy = "lesson",fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    List<LessonContent> lessonContents;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;
    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;
}
