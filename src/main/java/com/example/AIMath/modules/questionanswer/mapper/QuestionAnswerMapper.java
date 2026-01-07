package com.example.AIMath.modules.questionanswer.mapper;

import com.example.AIMath.modules.question.dto.response.AIAnswerResponse;
import com.example.AIMath.modules.question.dto.response.AIFillBlankAnswerResponse;
import com.example.AIMath.modules.questionanswer.dto.request.AnswerCreationRequest;
import com.example.AIMath.modules.questionanswer.dto.request.AnswerUpdateRequest;
import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerAdminResponse;
import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerResponse;
import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerResultResponse;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.questionfillblank.entity.QuestionFillBlankAnswer;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface QuestionAnswerMapper {
    @Mapping(target = "question", ignore = true)
    QuestionAnswer toQuestionAnswerEntity(AnswerCreationRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "question", ignore = true)
    QuestionAnswer toQuestionAnswerEntity(AnswerUpdateRequest request);

    @Mapping(source = "question.id", target = "questionId")
    QuestionAnswerAdminResponse toQuestionAnswerAdminResponse(QuestionAnswer answer);
    @Mapping(source = "question.id", target = "questionId")
    QuestionAnswerResponse toQuestionAnswerResponse(QuestionAnswer answer);

    QuestionAnswerResultResponse toQuestionAnswerResultResponse(QuestionAnswer answer);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "question", ignore = true)
    void updateQuestionAnswer(@MappingTarget QuestionAnswer answer, AnswerUpdateRequest request);

    @Mapping(source = "isCorrect", target = "isCorrect")
    QuestionAnswer toQuestionAnswerEntity(AIAnswerResponse response);
    List<QuestionAnswer> toListQuestionAnswerEntity(List<AIAnswerResponse> responses);
}
