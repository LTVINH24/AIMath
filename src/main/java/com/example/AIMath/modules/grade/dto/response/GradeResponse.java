package com.example.AIMath.modules.grade.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GradeResponse {
    private Long id;
    private String name;
    private String code;
    private String description;
    private Integer displayOrder;
    private Boolean isActive;
    private String iconUrl;
    private String colorCode;
}
