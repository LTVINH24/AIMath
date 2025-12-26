package com.example.AIMath.modules.chapter.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ChapterCreationRequest {
    Long gradeId;
    String semester;
    String name;
    String description;
    Integer displayOrder;
    Boolean isActive;
    String thumbnailUrl;
    BigDecimal estimatedHours;
}
