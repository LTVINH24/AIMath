package com.example.AIMath.modules.lesson.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class LessonResponse {
    Long id;
    Long chapterId;
    String name;
    String description;
    Integer displayOrder;
    Boolean isActive;
    String thumbnailUrl;
}
