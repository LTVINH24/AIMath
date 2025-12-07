package com.example.AIMath.modules.question.dto.request;

import com.example.AIMath.modules.question.enums.QuestionType;
import com.example.AIMath.modules.questionanswer.dto.request.AnswerCreationRequest;
import com.example.AIMath.modules.questionanswer.dto.request.AnswerUpdateRequest;
import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerCreationRequest;
import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerUpdateRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class QuestionUpdateRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long id;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long lessonId;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    QuestionType questionType;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String content;
    String difficulty;
    String explanation;
    List<AnswerUpdateRequest> questionAnswers;
    List<FillBlankAnswerUpdateRequest>questionFillBlankAnswers;
}
