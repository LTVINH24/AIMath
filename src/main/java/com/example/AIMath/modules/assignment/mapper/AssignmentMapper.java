package com.example.AIMath.modules.assignment.mapper;

import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentUpdateRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentAdminResponse;
import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.questionanswer.mapper.QuestionAnswerMapper;
import com.example.AIMath.modules.questionfillblank.mapper.QuestionFillBlankAnswerMapper;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
uses = {
        QuestionAnswerMapper.class,
        QuestionFillBlankAnswerMapper.class
})
public interface AssignmentMapper {

    @Mapping(target = "lesson", ignore = true) // service automatically set grade
    @Mapping(target = "questionAnswers", ignore = true) // service set question answers
    @Mapping(target = "questionFillBlankAnswers", ignore = true) // service set question
    Assignment toQuestionEntity (AssignmentCreationRequest request);
    @Mapping(source = "lesson.id", target = "lessonId")
    AssignmentAdminResponse toQuestionAdminResponse(Assignment assignment);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lesson", ignore = true)
    @Mapping(target = "questionAnswers", ignore = true)
    @Mapping(target = "questionFillBlankAnswers", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateQuestion(@MappingTarget Assignment assignment, AssignmentUpdateRequest request);
}
