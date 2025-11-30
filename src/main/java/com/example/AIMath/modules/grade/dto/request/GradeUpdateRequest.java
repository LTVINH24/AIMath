package com.example.AIMath.modules.grade.dto.request;

import lombok.Data;

@Data
public class GradeUpdateRequest {
    private Long id;
    private String name;
    private String description;
    private Integer displayOrder;
    private Boolean isActive;
    private String iconUrl;
}
