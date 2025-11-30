package com.example.AIMath.modules.lessoncontent.entity;

import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.lesson.entity.Lesson;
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
@Table(name = "lesson_contents")
public class LessonContent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    // Many lesson content belong to 1 lesson
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_id", nullable = false)
    Lesson lesson;

    @Column(name = "content_type", nullable = false)
    String contentType;

    @Column(name= "content_url", nullable = false)
    String contentUrl;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    private java.time.LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    private java.time.LocalDateTime updatedAt;
}
