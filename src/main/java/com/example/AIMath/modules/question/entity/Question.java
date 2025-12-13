package com.example.AIMath.modules.question.entity;

import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.questionfillblank.entity.QuestionFillBlankAnswer;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "questions")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    // Many lesson content belong to 1 lesson
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_id", nullable = false)
    Lesson lesson;

    @Column(name = "question_type", nullable = false)
    String questionType;

    @Column(name= "content", nullable = false)
    String content;

    @Column(name="content_url")
    String contentUrl;

    @Column (name="difficulty")
    String difficulty;

    @Column(name="explanation")
    String explanation;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    List<QuestionAnswer> questionAnswers = new ArrayList<>();

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    List<QuestionFillBlankAnswer> questionFillBlankAnswers = new ArrayList<>();

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;
    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;

    public void addQuestionAnswer(QuestionAnswer answer) {
        questionAnswers.add(answer);
        answer.setQuestion(this);
    }
    public void removeQuestionAnswer(QuestionAnswer answer) {
        questionAnswers.remove(answer);
        answer.setQuestion(null);
    }
    public void addQuestionFillBlankAnswer(QuestionFillBlankAnswer answer) {
        questionFillBlankAnswers.add(answer);
        answer.setQuestion(this);
    }
    public void removeQuestionFillBlankAnswer(QuestionFillBlankAnswer answer) {
        questionFillBlankAnswers.remove(answer);
        answer.setQuestion(null);
    }
}
