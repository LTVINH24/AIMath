package com.example.AIMath.modules.assignmentquestion.entity;

import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.question.entity.Question;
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
@Table(name = "assignment_questions")
public class AssignmentQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id", nullable = false)
    Assignment assignment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    Question question;

    @Column(name = "points", nullable = false)
    Double points;

    @Column(name = "display_order")
    Integer displayOrder;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;
    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;
}
