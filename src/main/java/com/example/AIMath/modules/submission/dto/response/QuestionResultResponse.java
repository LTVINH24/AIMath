package com.example.AIMath.modules.submission.dto.response;

import com.example.AIMath.modules.question.dto.response.QuestionIncludeAnswerResponse;
import com.example.AIMath.modules.submissiondetail.dto.response.SubmissionDetailResponse;
import lombok.*;

import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor // Cần cho thư viện JSON
@AllArgsConstructor
public class QuestionResultResponse {
    Double pointInQuestion;
    Boolean isCorrect;
    QuestionIncludeAnswerResponse question;
    List<SubmissionDetailResponse> userAnswersDetails;
}
