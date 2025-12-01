package com.example.AIMath.modules.questionfillblank.mapper;

import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerAdminResponse;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerCreationRequest;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerAdminResponse;
import com.example.AIMath.modules.questionfillblank.entity.QuestionFillBlankAnswer;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface QuestionFillBlankAnswerMapper {
    QuestionFillBlankAnswer toQuestionFillBlankAnswerEntity(FillBlankAnswerCreationRequest request);
    QuestionFillBlankAnswerAdminResponse toQuestionAnswerAdminResponse(QuestionFillBlankAnswer answer);
}
