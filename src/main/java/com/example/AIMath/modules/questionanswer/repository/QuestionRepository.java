package com.example.AIMath.modules.questionanswer.repository;

import com.example.AIMath.modules.questionanswer.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long>
{

}
