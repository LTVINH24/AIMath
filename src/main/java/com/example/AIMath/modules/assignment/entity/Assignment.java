package com.example.AIMath.modules.assignment.entity;

import com.example.AIMath.modules.assignment.enums.AssignmentScope;
import com.example.AIMath.modules.assignment.enums.AssignmentType;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.grade.entity.Grade;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.question.enums.QuestionScope;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "assignments")
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "description")
    String description;

    @Column(name = "assignment_type", nullable = false)
    @Enumerated(EnumType.STRING)
    AssignmentType assignmentType;

    @Column(name="duration_minutes")
    Integer durationMinutes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_id")
    Lesson lesson;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chapter_id")
    Chapter chapter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grade_id")
    Grade grade;

    @OneToMany(mappedBy = "assignment", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AssignmentQuestion> assignmentQuestions = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "scope", nullable = false)
    @Builder.Default
    AssignmentScope scope = AssignmentScope.PUBLIC;

    @Column(name = "owner_id")
    UUID ownerId;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;
    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;

    public void addAssignmentQuestion(AssignmentQuestion assignmentQuestion) {
        assignmentQuestions.add(assignmentQuestion);
        assignmentQuestion.setAssignment(this);
    }
}
