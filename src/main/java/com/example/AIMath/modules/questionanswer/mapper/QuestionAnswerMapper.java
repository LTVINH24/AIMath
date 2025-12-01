package com.example.AIMath.modules.questionanswer.mapper;

import com.example.AIMath.modules.questionanswer.dto.request.AnswerCreationRequest;
import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerAdminResponse;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface QuestionAnswerMapper {
    QuestionAnswer toQuestionAnswerEntity(AnswerCreationRequest request);
    QuestionAnswerAdminResponse toQuestionAnswerAdminResponse(QuestionAnswer answer);
}
