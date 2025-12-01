package com.example.AIMath.modules.questionanswer.mapper;

import com.example.AIMath.modules.questionanswer.dto.request.AnswerCreationRequest;
import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerAdminResponse;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface QuestionAnswerMapper {
    @Mapping(target = "question", ignore = true)
    QuestionAnswer toQuestionAnswerEntity(AnswerCreationRequest request);
    @Mapping(source = "question.id", target = "questionId")
    QuestionAnswerAdminResponse toQuestionAnswerAdminResponse(QuestionAnswer answer);
}
