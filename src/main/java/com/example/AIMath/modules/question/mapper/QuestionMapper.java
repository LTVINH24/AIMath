package com.example.AIMath.modules.question.mapper;

import com.example.AIMath.modules.question.dto.request.QuestionCreationRequest;
import com.example.AIMath.modules.question.dto.response.QuestionAdminResponse;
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
}
