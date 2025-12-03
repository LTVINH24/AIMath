package com.example.AIMath.modules.assignmentquestion.mapper;

import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionCreationRequest;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AssignmentQuestionMapper {
    @Mapping(target = "assignment", ignore = true)
    @Mapping(target = "question", ignore = true)
    AssignmentQuestion toAssignmentQuestionEntity(AssignmentQuestionCreationRequest request);

}
