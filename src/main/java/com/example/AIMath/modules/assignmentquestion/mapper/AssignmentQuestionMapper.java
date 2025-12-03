package com.example.AIMath.modules.assignmentquestion.mapper;

import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentUpdateRequest;
import com.example.AIMath.modules.assignmentquestion.dto.response.AssignmentAdminResponse;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.questionanswer.mapper.QuestionAnswerMapper;
import com.example.AIMath.modules.questionfillblank.mapper.QuestionFillBlankAnswerMapper;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AssignmentQuestionMapper {

}
