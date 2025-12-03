package com.example.AIMath.modules.assignment.mapper;

import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentUpdateRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentAdminResponse;
import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.questionanswer.mapper.QuestionAnswerMapper;
import com.example.AIMath.modules.questionfillblank.mapper.QuestionFillBlankAnswerMapper;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AssignmentMapper {

}
