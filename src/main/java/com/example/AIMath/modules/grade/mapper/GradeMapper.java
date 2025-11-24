package com.example.AIMath.modules.grade.mapper;

import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.entity.Grade;
import org.springframework.stereotype.Component;

@Component
public class GradeMapper {

    public GradeResponse toResponse(Grade grade) {
        return GradeResponse.builder()
                .id(grade.getId())
                .name(grade.getName())
                .code(grade.getCode())
                .description(grade.getDescription())
                .displayOrder(grade.getDisplayOrder())
                .isActive(grade.getIsActive())
                .iconUrl(grade.getIconUrl())
                .colorCode(grade.getColorCode())
                .build();
    }
}
