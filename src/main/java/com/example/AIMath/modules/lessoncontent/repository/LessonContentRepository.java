package com.example.AIMath.modules.lessoncontent.repository;

import com.example.AIMath.modules.lessoncontent.entity.LessonContent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonContentRepository extends JpaRepository<LessonContent, Long>
{

}
