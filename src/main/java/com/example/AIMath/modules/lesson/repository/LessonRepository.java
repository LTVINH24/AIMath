package com.example.AIMath.modules.lesson.repository;

import com.example.AIMath.modules.lesson.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long>
{
    List<Lesson> findByChapterIdOrderByDisplayOrderAsc(Long chapterId);
    List<Lesson> findByChapterId(Long chapterId);
}
