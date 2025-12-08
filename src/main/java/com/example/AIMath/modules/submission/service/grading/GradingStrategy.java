package com.example.AIMath.modules.submission.service.grading;

import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.submission.dto.GradingResult;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;

import java.util.List;

public interface GradingStrategy {
    String getQuestionType();
    GradingResult grade(Question question, List<SubmissionDetailRequest> userAnswers, Double maxPoints, Submission submission);
}
