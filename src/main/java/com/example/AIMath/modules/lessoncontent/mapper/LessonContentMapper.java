package com.example.AIMath.modules.lessoncontent.mapper;

import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentCreationRequest;
import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentUpdateRequest;
import com.example.AIMath.modules.lessoncontent.dto.response.LessonContentResponse;
import com.example.AIMath.modules.lessoncontent.entity.LessonContent;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface LessonContentMapper {

    @Mapping(target = "lesson", ignore = true) // service automatically set grade
    LessonContent toLessonContentEntity(LessonContentCreationRequest request);

    @Mapping(target = "lessonId", source = "lesson.id")
    LessonContentResponse toLessonResponse(LessonContent lessonContent);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true) // update in service if needed
    @Mapping(target = "chapter", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateLesson(@MappingTarget LessonContent lessonContent, LessonContentUpdateRequest request);
}
