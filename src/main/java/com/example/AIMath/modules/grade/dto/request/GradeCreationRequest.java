package com.example.AIMath.modules.grade.dto.request;

import lombok.Data;

@Data
public class GradeCreationRequest {
    private String name;
    private String code;
    private String description;
    private Integer displayOrder;
    private Boolean isActive;
    private String iconUrl;
    private String colorCode;
}
