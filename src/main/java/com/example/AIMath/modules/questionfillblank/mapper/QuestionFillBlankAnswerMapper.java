package com.example.AIMath.modules.questionfillblank.mapper;


import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerCreationRequest;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerAdminResponse;
import com.example.AIMath.modules.questionfillblank.entity.QuestionFillBlankAnswer;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface QuestionFillBlankAnswerMapper {
    @Mapping(target = "question", ignore = true)
    QuestionFillBlankAnswer toQuestionFillBlankAnswerEntity(FillBlankAnswerCreationRequest request);
    @Mapping(source = "question.id", target = "questionId")
    QuestionFillBlankAnswerAdminResponse toQuestionAnswerAdminResponse(QuestionFillBlankAnswer answer);
}
