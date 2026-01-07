package com.example.AIMath.modules.questionfillblank.mapper;


import com.example.AIMath.modules.question.dto.response.AIFillBlankAnswerResponse;
import com.example.AIMath.modules.questionanswer.dto.request.AnswerUpdateRequest;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerCreationRequest;
import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerUpdateRequest;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerAdminResponse;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerResponse;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerResultResponse;
import com.example.AIMath.modules.questionfillblank.entity.QuestionFillBlankAnswer;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface QuestionFillBlankAnswerMapper {
    @Mapping(target = "question", ignore = true)
    QuestionFillBlankAnswer toQuestionFillBlankAnswerEntity(FillBlankAnswerCreationRequest request);
    @Mapping(source = "question.id", target = "questionId")
    QuestionFillBlankAnswerAdminResponse toQuestionAnswerAdminResponse(QuestionFillBlankAnswer answer);

    @Mapping(source = "question.id", target = "questionId")
    QuestionFillBlankAnswerResponse toQuestionAnswerResponse(QuestionFillBlankAnswer answer);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "question", ignore = true)
    QuestionFillBlankAnswer toQuestionFillBlankAnswerEntity(FillBlankAnswerUpdateRequest request);

    QuestionFillBlankAnswerResultResponse toQuestionAnswerResultResponse(QuestionFillBlankAnswer answer);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "question", ignore = true)
    void updateQuestionFillBlankAnswer(@MappingTarget QuestionFillBlankAnswer answer, FillBlankAnswerUpdateRequest request);
    List<QuestionFillBlankAnswer> toListQuestionFillBlankAnswerEntity(List<AIFillBlankAnswerResponse> responses);
}
