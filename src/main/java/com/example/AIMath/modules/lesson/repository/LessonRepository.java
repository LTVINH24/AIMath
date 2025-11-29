package com.example.AIMath.modules.lesson.repository;

import com.example.AIMath.modules.lesson.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonRepository extends JpaRepository<Lesson, Long>
{
}
