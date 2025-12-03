package com.example.AIMath.modules.assignment.service;

import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignment.mapper.AssignmentMapper;
import com.example.AIMath.modules.assignment.repository.AssignmentRepository;
import com.example.AIMath.modules.assignmentquestion.dto.response.AssignmentQuestionResponse;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AssignmentService {
    AssignmentRepository assignmentRepository;
    AssignmentMapper assignmentMapper;
    LessonService lessonService;
    ChapterService chapterService;
    public AssignmentResponse createAssignment(AssignmentCreationRequest request){
        Assignment assignment = assignmentMapper.toAssignmentEntity(request);
        assignmentLinkToParent(assignment,request);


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
