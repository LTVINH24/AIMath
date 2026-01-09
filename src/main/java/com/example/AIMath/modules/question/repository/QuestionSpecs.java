package com.example.AIMath.modules.question.repository;

import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.grade.entity.Grade;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.question.dto.request.QuestionFilterRequest;
import com.example.AIMath.modules.question.entity.Question;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import java.util.ArrayList;
import java.util.List;

public class QuestionSpecs {
    public static Specification<Question> filterBy(QuestionFilterRequest filterRequest) {
        return (root,query,cb)->{
            List<Predicate> predicates = new ArrayList<>();
            if(filterRequest.getQuestionScope()!=null)
            {
                predicates.add(cb.equal(root.get("scope"), filterRequest.getQuestionScope()));
            }

            if (filterRequest.getQuestionType()!=null)
            {
                predicates.add(cb.equal(root.get("questionType"), filterRequest.getQuestionType().name()));
            }


            if(filterRequest.getLessonId()!=null)
            {
                predicates.add(cb.equal(root.get("lesson").get("id"), filterRequest.getLessonId()));
            }

            else if (filterRequest.getChapterId()!=null)
            {
                Join<Question, Lesson> lessonJoin = root.join("lesson", JoinType.INNER);
                Join<Lesson,Chapter > chapterJoin = lessonJoin.join("chapter", JoinType.INNER);
                predicates.add(cb.equal(chapterJoin.get("id"), filterRequest.getChapterId()));
            }

            else if (filterRequest.getGradeId()!=null)
            {
                Join<Question, Lesson> lessonJoin = root.join("lesson", JoinType.INNER);
                Join<Lesson, Chapter> chapterJoin = lessonJoin.join("chapter", JoinType.INNER);
                Join<Chapter, Grade> gradeJoin = chapterJoin.join("grade", JoinType.INNER);
                predicates.add(cb.equal(gradeJoin.get("id"), filterRequest.getGradeId()));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
