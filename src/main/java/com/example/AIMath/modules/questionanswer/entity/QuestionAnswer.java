package com.example.AIMath.modules.questionanswer.entity;

import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.questionanswer.enums.MatchingColumn;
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
@Table(name = "question_answers")
public class QuestionAnswer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    // Many lesson content belong to 1 lesson
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    Question question;

    @Column(name = "content", nullable = false)
    String content;

    @Column(name="content_url")
    String contentUrl;

    @Column(name= "is_correct")
    Boolean isCorrect;

    @Column(name= "match_key")
    String matchKey;

    @Enumerated(EnumType.STRING)
    @Column(name = "matching_column")
    MatchingColumn matchingColumn;

    @Column(name = "display_order")
    Integer displayOrder;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;
    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;
}
