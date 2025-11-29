package com.example.AIMath.modules.chapter.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ChapterResponse {

    Long id;
    Long gradeId;
    String name;
    String code;
    String description;
    Integer displayOrder;
    Boolean isActive;
    String thumbnailUrl;
    BigDecimal estimatedHours;
}
