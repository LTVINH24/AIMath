package com.example.AIMath.modules.assignment.repository;

import com.example.AIMath.modules.assignment.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long>, JpaSpecificationExecutor<Assignment>
{
    List<Assignment> findByLessonId(Long id);
    List<Assignment> findByChapterId(Long chapterId);
    List<Assignment> findByGradeId(Long gradeId);
}
