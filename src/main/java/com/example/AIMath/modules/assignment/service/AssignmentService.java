package com.example.AIMath.modules.assignment.service;

import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignment.mapper.AssignmentMapper;
import com.example.AIMath.modules.assignment.repository.AssignmentRepository;
import com.example.AIMath.modules.assignmentquestion.dto.response.AssignmentQuestionResponse;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.assignmentquestion.mapper.AssignmentQuestionMapper;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.question.service.QuestionService;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AssignmentService {
    AssignmentRepository assignmentRepository;
    AssignmentMapper assignmentMapper;
    LessonService lessonService;
    ChapterService chapterService;
    QuestionService questionService;
    AssignmentQuestionMapper assignmentQuestionMapper;
    @Transactional
    public AssignmentResponse createAssignment(AssignmentCreationRequest request){
        Assignment assignment = assignmentMapper.toAssignmentEntity(request);
        assignmentLinkToParent(assignment,request);

        request.getAssignmentQuestions().forEach(assignmentQuestionRequest -> {
            Question question = questionService.getQuestionOrThrow(assignmentQuestionRequest.getQuestionId());
            AssignmentQuestion assignmentQuestion = assignmentQuestionMapper.toAssignmentQuestionEntity(assignmentQuestionRequest);
            assignmentQuestion.setQuestion(question);
            assignment.addAssignmentQuestion(assignmentQuestion);
        });

        return assignmentMapper.toAssignmentResponse(assignmentRepository.save(assignment));
    }

    private void assignmentLinkToParent(Assignment assignment,AssignmentCreationRequest request) {
        int count=0;
        if(request.getLessonId()!=null)count++;
        if(request.getChapterId()!=null)count++;
        if(request.getGradeId()!=null)count++;
        if(count!=1)
        {
            throw new AppException(ErrorCode.INVALID_ASSIGNMENT_TYPE);
        }
        if(request.getLessonId()!=null){
            assignment.setLesson(lessonService.getLessonOrThrow(request.getLessonId()));
        }
        else if(request.getChapterId()!=null){
            assignment.setChapter(chapterService.getChapterOrThrow(request.getChapterId()));
        }
        else{
            assignment.setGrade(chapterService.getGradeOrThrow(request.getGradeId()));
        }
    }
}
