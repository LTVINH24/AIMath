package com.example.AIMath.modules.question.dto.request;

import com.example.AIMath.modules.question.enums.QuestionScope;
import com.example.AIMath.modules.question.enums.QuestionType;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionFilterRequest {
    Long gradeId;
    Long chapterId;
    Long lessonId;
    QuestionType questionType;
    QuestionScope questionScope;
}
