package com.example.AIMath.modules.lessoncontent.mapper;

import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentCreationRequest;
import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentUpdateRequest;
import com.example.AIMath.modules.lessoncontent.dto.response.LessonContentResponse;
import com.example.AIMath.modules.lessoncontent.entity.LessonContent;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LessonContentMapper {

    @Mapping(target = "lesson", ignore = true) // service automatically set grade
    LessonContent toLessonContentEntity(LessonContentCreationRequest request);

    @Mapping(target = "lessonId", source = "lesson.id")
    LessonContentResponse toLessonContentResponse(LessonContent lessonContent);
    @Mapping(target = "lessonId", source = "lesson.id")
    List<LessonContentResponse> toLessonContentResponses(List<LessonContent> lessonContents);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true) // update in service if needed
    @Mapping(target = "lesson", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateLessonContent(@MappingTarget LessonContent lessonContent, LessonContentUpdateRequest request);
}
