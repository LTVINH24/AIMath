package com.example.AIMath.modules.question.mapper;

import com.example.AIMath.modules.question.dto.request.QuestionCreationRequest;
import com.example.AIMath.modules.question.dto.request.QuestionUpdateRequest;
import com.example.AIMath.modules.question.dto.response.AIQuestionResponse;
import com.example.AIMath.modules.question.dto.response.QuestionAdminResponse;
import com.example.AIMath.modules.question.dto.response.QuestionIncludeAnswerResponse;
import com.example.AIMath.modules.question.dto.response.QuestionResponse;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.questionanswer.mapper.QuestionAnswerMapper;
import com.example.AIMath.modules.questionfillblank.mapper.QuestionFillBlankAnswerMapper;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
uses = {
        QuestionAnswerMapper.class,
        QuestionFillBlankAnswerMapper.class
})
public interface QuestionMapper {

    @Mapping(target = "lesson", ignore = true) // service automatically set grade
    @Mapping(target = "questionAnswers", ignore = true) // service set question answers
    @Mapping(target = "questionFillBlankAnswers", ignore = true) // service set question
    Question toQuestionEntity (QuestionCreationRequest request);
    @Mapping(source = "lesson.id", target = "lessonId")
    QuestionAdminResponse toQuestionAdminResponse(Question question);

    @Mapping(source = "lesson.id", target = "lessonId")
    QuestionResponse toQuestionResponse(Question question);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lesson", ignore = true)
    @Mapping(target = "questionAnswers", ignore = true)
    @Mapping(target = "questionFillBlankAnswers", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateQuestion(@MappingTarget Question question, QuestionUpdateRequest request);

    @Mapping(target="questionType", ignore = true)
    Question toQuestionEntity(AIQuestionResponse response);

}
