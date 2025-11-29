package com.example.AIMath.modules.grade.mapper;

import com.example.AIMath.modules.grade.dto.request.GradeCreationRequest;
import com.example.AIMath.modules.grade.dto.request.GradeUpdateRequest;
import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.entity.Grade;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface GradeMapper {

    GradeResponse toResponse(Grade grade);

    Grade toEntity(GradeCreationRequest request);

    void updateEntityFromRequest(GradeUpdateRequest request, @MappingTarget Grade grade);
}
