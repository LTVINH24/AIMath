package com.example.AIMath.modules.questionfillblank.entity;

import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.question.entity.Question;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "fill_blank_answers")
public class QuestionFillBlankAnswer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    // Many lesson content belong to 1 lesson
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    Question question;

    @Column(name = "blank_index")
    Integer blankIndex;

    @Column(name = "answer_text", nullable = false)
    String answerText;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;
    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;
}
