package com.example.AIMath.modules.submission.service.grading;

import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.submission.dto.GradingResult;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SingleChoiceStrategy implements GradingStrategy {
    @Override
    public String getQuestionType() {
        return "SINGLE_CHOICE";
    }

    @Override
    public GradingResult grade(Question question, SubmissionDetailRequest userAnswerRequest, Double points, Submission submission) {
        Long userSelectedId = userAnswerRequest.getSingleChoice() != null ? userAnswerRequest.getSingleChoice().getSelectedAnswerId() : null;
        boolean isCorrect = question.getQuestionAnswers().stream()
                .anyMatch(questionAnswer->questionAnswer.getId().equals(userSelectedId)
                        && Boolean.TRUE.equals(questionAnswer.getIsCorrect()));
        Double earnedPoints = isCorrect ? points : 0.0;

        SubmissionDetail detail = SubmissionDetail.builder()
                .submission(submission)
                .question(question)
                .selectedAnswerId(userSelectedId)
                .isCorrect(isCorrect)
                .pointsEarned(earnedPoints)
                .build();
        return GradingResult.builder()
                .score(earnedPoints)
                .details(List.of(detail))
                .build();
    }
}
