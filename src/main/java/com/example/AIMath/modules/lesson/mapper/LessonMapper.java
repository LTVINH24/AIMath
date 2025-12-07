package com.example.AIMath.modules.lesson.mapper;

import com.example.AIMath.modules.lesson.dto.request.LessonCreationRequest;
import com.example.AIMath.modules.lesson.dto.request.LessonUpdateRequest;
import com.example.AIMath.modules.lesson.dto.response.LessonDetailResponse;
import com.example.AIMath.modules.lesson.dto.response.LessonResponse;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lessoncontent.mapper.LessonContentMapper;
import com.example.AIMath.modules.user.dto.request.UserCreationRequest;
import com.example.AIMath.modules.user.dto.request.UserUpdateRequest;
import com.example.AIMath.modules.user.dto.response.UserResponse;
import com.example.AIMath.modules.user.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring",uses = {
        LessonContentMapper.class
})
public interface LessonMapper {

    @Mapping(target = "chapter", ignore = true) // service automatically set grade
    Lesson toLessonEntity(LessonCreationRequest request);
    @Mapping(target = "chapterId", source = "chapter.id")
    LessonResponse toLessonResponse(Lesson lesson);

    @Mapping(target = "chapterId", source = "chapter.id")
    LessonDetailResponse toLessonDetailResponse(Lesson lesson);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true) // update in service if needed
    @Mapping(target = "chapter", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateLesson(@MappingTarget Lesson lesson, LessonUpdateRequest request);
}
