package com.example.AIMath.modules.chapter.repository;

import com.example.AIMath.modules.chapter.entity.Chapter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChapterRepository extends JpaRepository<Chapter, Long> {

    List<Chapter> findByGradeIdOrderByDisplayOrderAsc(Long gradeId);
    List<Chapter> findByGradeIdAndSemester(Long gradeId, String semester);
}
