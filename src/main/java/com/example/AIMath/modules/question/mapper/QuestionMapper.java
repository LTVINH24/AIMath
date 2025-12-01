package com.example.AIMath.modules.question.mapper;

import com.example.AIMath.modules.question.dto.request.QuestionCreationRequest;
import com.example.AIMath.modules.question.entity.Question;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface QuestionMapper {

    Question toQuestionEntity (QuestionCreationRequest request);

}
