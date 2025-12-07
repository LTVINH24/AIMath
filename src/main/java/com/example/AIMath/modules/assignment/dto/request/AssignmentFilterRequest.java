package com.example.AIMath.modules.assignment.dto.request;

import com.example.AIMath.modules.assignment.enums.AssignmentType;
import lombok.Data;

@Data
public class AssignmentFilterRequest {
    Long gradeId;
    Long chapterId;
    Long lessonId;
    AssignmentType assignmentType;
}
