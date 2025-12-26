package com.example.AIMath.modules.chapter.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ChapterUpdateRequest {
    Long id;
    String semester;
    Long gradeId;
    String name;
    String description;
    Integer displayOrder;
    Boolean isActive;
    String thumbnailUrl;
    BigDecimal estimatedHours;
}
