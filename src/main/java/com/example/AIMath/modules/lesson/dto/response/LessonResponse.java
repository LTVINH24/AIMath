package com.example.AIMath.modules.lesson.dto.response;

import com.example.AIMath.modules.lessoncontent.dto.response.LessonContentResponse;
import com.example.AIMath.modules.lessoncontent.entity.LessonContent;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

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
