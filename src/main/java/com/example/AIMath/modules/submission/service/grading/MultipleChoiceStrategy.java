package com.example.AIMath.modules.submission.service.grading;

import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.submission.dto.GradingResult;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class MultipleChoiceStrategy implements GradingStrategy {
    @Override
    public String getQuestionType() {
        return "MULTIPLE_CHOICE";
    }

    @Override
    public GradingResult grade(Question question, SubmissionDetailRequest userAnswerRequest, Double points, Submission submission) {
        // Extract selected answer IDs from user answers
        Set<Long> userAnswerIds = userAnswers.stream()
                .map(SubmissionDetailRequest::getSelectedAnswerId)
                .collect(Collectors.toSet());

        // Extract correct answer IDs from the question in the database
        Set<Long> correctAnswerIds = question.getQuestionAnswers().stream()
                .filter(answer -> Boolean.TRUE.equals(answer.getIsCorrect()))
                .map(QuestionAnswer::getId)
                .collect(Collectors.toSet());
        // Compare the two sets to determine if the user's answers are correct
        boolean isCorrect = userAnswerIds.equals(correctAnswerIds);

        Double earnedPoints = isCorrect ? points : 0.0;

        List<SubmissionDetail> details = userAnswers.stream().map(
                answer->SubmissionDetail.builder()
                        .submission(submission)
                        .question(question)
                        .selectedAnswerId(answer.getSelectedAnswerId())
                        .isCorrect(correctAnswerIds.contains(answer.getSelectedAnswerId()))
                        .pointsEarned(0.0)
                        .build()
        ).toList();
        return  GradingResult.builder()
                .score(earnedPoints)
                .details(details)
                .build();
    }
}
