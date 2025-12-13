package com.example.AIMath.modules.submissiondetail.entity;

import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.grade.entity.Grade;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.submission.entity.Submission;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;


@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "submission_details")
public class SubmissionDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "submission_id")
    Submission submission;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    Question question;

    @Column(name = "selected_answer_id")
    Long selectedAnswerId;

    @Column(name = "matching_answer_id")
    Long matchingAnswerId;

    @Column(name = "blank_index")
    Integer blankIndex;

    @Column(name = "answer_text")
    String answerText;

    @Column(name = "points_earned")
    Double pointsEarned;

    @Column(name = "is_correct")
    Boolean isCorrect;
}
