package com.example.AIMath.modules.assignment.repository;

import com.example.AIMath.modules.assignment.dto.request.AssignmentFilterRequest;
import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.lesson.entity.Lesson;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public class AssignmentSpecs {
    public static Specification<Assignment> filterBy(AssignmentFilterRequest filterRequest) {
        return (root,query,cb)->{
            List<Predicate> predicates = new ArrayList<>();

            if(filterRequest.getAssignmentType()!=null){
                predicates.add(cb.equal(root.get("assignmentType"), filterRequest.getAssignmentType()));
            }

            if(filterRequest.getLessonId()!=null){
                predicates.add(cb.equal(root.get("lesson").get("id"),filterRequest.getLessonId()));
            } else if (filterRequest.getChapterId()!=null) {
                Long chapterId = filterRequest.getChapterId();
                Predicate directChapter = cb.equal(root.get("chapter").get("id"), chapterId);

                Join<Assignment, Lesson> lessonJoin = root.join("lesson", JoinType.LEFT);
                Predicate viaLesson = cb.equal(lessonJoin.get("chapter").get("id"), chapterId);

                predicates.add(cb.or(directChapter, viaLesson));
            } else if (filterRequest.getGradeId()!=null) {
                Long  gradeId = filterRequest.getGradeId();
                Predicate directGrade = cb.equal(root.get("grade").get("id"), gradeId);

                Join<Assignment, Chapter>  chapterJoin = root.join("chapter", JoinType.LEFT);
                Predicate viaChapter = cb.equal(chapterJoin.get("grade").get("id"), gradeId);


                Join<Assignment, Lesson> lessonJoin = root.join("lesson", JoinType.LEFT);
                Join<Lesson, Chapter> lessonChapterJoin = lessonJoin.join("chapter", JoinType.LEFT);

                Predicate viaLesson = cb.equal(lessonChapterJoin.get("grade").get("id"), gradeId);
                predicates.add(cb.or(directGrade, viaChapter, viaLesson));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
