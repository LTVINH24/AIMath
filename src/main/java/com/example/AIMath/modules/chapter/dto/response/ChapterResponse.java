package com.example.AIMath.modules.chapter.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ChapterResponse {
    Long id;
    Long gradeId;
    String semester;
    String name;
    String description;
    Integer displayOrder;
    Boolean isActive;
    String thumbnailUrl;
    BigDecimal estimatedHours;
}
