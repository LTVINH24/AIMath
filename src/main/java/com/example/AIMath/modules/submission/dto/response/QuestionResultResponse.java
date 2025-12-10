package com.example.AIMath.modules.submission.dto.response;

import com.example.AIMath.modules.submissiondetail.dto.response.SubmissionDetailResponse;
import lombok.*;

import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor // Cần cho thư viện JSON
@AllArgsConstructor
public class QuestionResultResponse {
    Long questionId;
    Boolean isCorrect;
    List<SubmissionDetailResponse> answerDetails;
}
