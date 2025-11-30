package com.example.AIMath.modules.chapter.mapper;

import com.example.AIMath.modules.chapter.dto.request.ChapterCreationRequest;
import com.example.AIMath.modules.chapter.dto.request.ChapterUpdateRequest;
import com.example.AIMath.modules.chapter.dto.response.ChapterResponse;
import com.example.AIMath.modules.chapter.entity.Chapter;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ChapterMapper {

    @Mapping(source = "grade.id", target = "gradeId")
    ChapterResponse toResponse(Chapter chapter);

    // Map from request to entity for creation
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "grade", ignore = true) // service automatically set grade
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Chapter toEntity(ChapterCreationRequest request);

    // Update entity from update request (PATCH)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "grade", ignore = true) // update in service if needed
    @Mapping(target = "updatedAt", ignore = true)
    void updateChapter(@MappingTarget Chapter chapter, ChapterUpdateRequest request);
}
