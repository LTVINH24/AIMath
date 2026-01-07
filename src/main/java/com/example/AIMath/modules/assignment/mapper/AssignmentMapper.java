package com.example.AIMath.modules.assignment.mapper;

import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentUpdateRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentLessonResponse;
import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignmentquestion.mapper.AssignmentQuestionMapper;
import com.example.AIMath.modules.question.dto.request.QuestionUpdateRequest;
import com.example.AIMath.modules.question.entity.Question;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {
        AssignmentQuestionMapper.class
})
public interface AssignmentMapper {
    @Mapping(target = "lesson", ignore = true)
    @Mapping(target = "chapter", ignore = true)
    @Mapping(target = "grade", ignore = true)
    @Mapping(target = "assignmentQuestions", ignore = true)
    Assignment toAssignmentEntity(AssignmentCreationRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lesson", ignore = true)
    @Mapping(target = "chapter", ignore = true)
    @Mapping(target = "grade", ignore = true)
    @Mapping(target = "updatedAt",  ignore = true)
    @Mapping(target = "assignmentQuestions", ignore = true)
    void updateAssignment(@MappingTarget Assignment assignment, AssignmentUpdateRequest request);

    @Mapping(target = "lessonId", source = "lesson.id")
    @Mapping(target = "chapterId", source = "chapter.id")
    @Mapping(target = "gradeId", source = "grade.id")
    AssignmentResponse toAssignmentResponse(Assignment assignment);

    AssignmentLessonResponse toAssignmentLessonResponse(Assignment assignment);

    AssignmentCreationRequest toAssignmentCreationRequest(AssignmentUpdateRequest request);
}
