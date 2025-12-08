package com.example.AIMath.modules.submission.entity;

import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.grade.entity.Grade;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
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
@Table(name = "submissions")
public class Submission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id")
    Assignment assignment;

    @Column(name = "user_id", nullable = false)
    UUID userId;

    @Column(name = "score", nullable = false)
    Double score;

    @OneToMany(mappedBy = "submission", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    List<SubmissionDetail> submissionDetails = new ArrayList<>();

    @CreationTimestamp
    @Column(name="started_at", nullable = false,  updatable = false)
    Instant startedAt;
    @UpdateTimestamp
    @Column(name="submitted_at")
    Instant submittedAt;

    public void addSubmissionDetail(SubmissionDetail submissionDetail) {
        submissionDetails.add(submissionDetail);
        submissionDetail.setSubmission(this);
    }
}
