package com.example.AIMath.modules.questionanswer.mapper;

import com.example.AIMath.modules.questionanswer.dto.request.QuestionCreationRequest;
import com.example.AIMath.modules.questionanswer.dto.request.QuestionUpdateRequest;
import com.example.AIMath.modules.questionanswer.dto.response.QuestionResponse;
import com.example.AIMath.modules.questionanswer.entity.Question;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface QuestionMapper {

    @Mapping(target = "lesson", ignore = true) // service automatically set grade
    Question toLessonContentEntity(QuestionCreationRequest request);

    @Mapping(target = "lessonId", source = "lesson.id")
    QuestionResponse toLessonContentResponse(Question question);
    List<QuestionResponse> toLessonContentResponses(List<Question> questions);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true) // update in service if needed
    @Mapping(target = "lesson", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateLessonContent(@MappingTarget Question question, QuestionUpdateRequest request);
}
