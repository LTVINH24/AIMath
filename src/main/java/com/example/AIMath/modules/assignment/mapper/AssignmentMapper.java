package com.example.AIMath.modules.assignment.mapper;

import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.entity.Assignment;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AssignmentMapper {
    @Mapping(target = "lesson", ignore = true)
    @Mapping(target = "chapter", ignore = true)
    @Mapping(target = "grade", ignore = true)
    @Mapping(target = "assignmentQuestions", ignore = true)
    Assignment toAssignmentEntity(AssignmentCreationRequest request);
}
