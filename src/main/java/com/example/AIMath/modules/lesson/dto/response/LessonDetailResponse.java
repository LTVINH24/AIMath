package com.example.AIMath.modules.lesson.dto.response;

import com.example.AIMath.modules.assignment.dto.response.AssignmentLessonResponse;
import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.lessoncontent.dto.response.LessonContentResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class LessonDetailResponse {
    Long id;
    Long chapterId;
    String name;
    String description;
    Integer displayOrder;
    Boolean isActive;
    String thumbnailUrl;
    List<LessonContentResponse> lessonContents;
    List<AssignmentLessonResponse> assignments;
}
