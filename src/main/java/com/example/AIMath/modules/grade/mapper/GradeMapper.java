package com.example.AIMath.modules.grade.mapper;

import com.example.AIMath.modules.grade.dto.request.GradeCreateRequest;
import com.example.AIMath.modules.grade.dto.request.GradeUpdateRequest;
import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.entity.Grade;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface GradeMapper {

    GradeResponse toResponse(Grade grade);

    Grade toEntity(GradeCreateRequest request);

    void updateEntityFromRequest(GradeUpdateRequest request, @MappingTarget Grade grade);
}
