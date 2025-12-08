package com.example.AIMath.modules.submissiondetail.mapper;

import com.example.AIMath.modules.assignmentquestion.mapper.AssignmentQuestionMapper;
import com.example.AIMath.modules.submission.dto.request.SubmissionCreationRequest;
import com.example.AIMath.modules.submission.dto.response.SubmissionResponse;
import com.example.AIMath.modules.submission.entity.Submission;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {
        AssignmentQuestionMapper.class
})
public interface SubmissionDetailMapper {
    @Mapping(target = "lesson", ignore = true)
    @Mapping(target = "chapter", ignore = true)
    @Mapping(target = "grade", ignore = true)
    @Mapping(target = "assignmentQuestions", ignore = true)
    Submission toAssignmentEntity(SubmissionCreationRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lesson", ignore = true)
    @Mapping(target = "chapter", ignore = true)
    @Mapping(target = "grade", ignore = true)
    @Mapping(target = "updatedAt",  ignore = true)
    @Mapping(target = "assignmentQuestions", ignore = true)
    void updateAssignment(@MappingTarget Submission submission, AssignmentUpdateRequest request);

    @Mapping(target = "lessonId", source = "lesson.id")
    @Mapping(target = "chapterId", source = "chapter.id")
    @Mapping(target = "gradeId", source = "grade.id")
    SubmissionResponse toAssignmentResponse(Submission submission);

    SubmissionCreationRequest toAssignmentCreationRequest(AssignmentUpdateRequest request);
}
