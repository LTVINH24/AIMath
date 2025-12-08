package com.example.AIMath.modules.submissiondetail.repository;

import com.example.AIMath.modules.submission.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface SubmissionDetailRepository extends JpaRepository<Submission, Long>, JpaSpecificationExecutor<Submission>
{
    List<Submission> findByLessonId(Long id);
    List<Submission> findByChapterId(Long chapterId);
    List<Submission> findByGradeId(Long gradeId);
}
