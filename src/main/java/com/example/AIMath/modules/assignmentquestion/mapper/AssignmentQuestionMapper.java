package com.example.AIMath.modules.assignmentquestion.mapper;

import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionCreationRequest;
import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionUpdateRequest;
import com.example.AIMath.modules.assignmentquestion.dto.response.AssignmentQuestionResponse;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AssignmentQuestionMapper {
    @Mapping(target = "assignment", ignore = true)
    @Mapping(target = "question", ignore = true)
    AssignmentQuestion toAssignmentQuestionEntity(AssignmentQuestionCreationRequest request);


    @Mapping(target = "assignment", ignore = true)
    @Mapping(target = "question", ignore = true)
    AssignmentQuestion toAssignmentQuestionEntity(AssignmentQuestionUpdateRequest request);

    @Mapping(target = "questionId", source = "question.id")
    AssignmentQuestionResponse toAssignmentQuestionResponse(AssignmentQuestion assignmentQuestion);

    @Mapping(target = "id", ignore = true)
    void updateAssignmentQuestion(@MappingTarget AssignmentQuestion assignmentQuestion, AssignmentQuestionUpdateRequest request);
}
