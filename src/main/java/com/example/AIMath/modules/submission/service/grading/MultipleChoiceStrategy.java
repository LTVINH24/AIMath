package com.example.AIMath.modules.submission.service.grading;

import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.submission.dto.GradingResult;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.dto.request.MultipleChoiceRequest;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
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

        Set<Long> userSelectedIds = userAnswerRequest.getMultipleChoice() != null ?
                userAnswerRequest.getMultipleChoice().stream().map(MultipleChoiceRequest::getSelectedAnswerId).collect(Collectors.toSet()) :
                Collections.emptySet();

        Set<Long> correctAnswerIds = question.getQuestionAnswers().stream()
                .filter(answer -> Boolean.TRUE.equals(answer.getIsCorrect()))
                .map(QuestionAnswer::getId)
                .collect(Collectors.toSet());
        boolean isCorrect = userSelectedIds.equals(correctAnswerIds);

        Double earnedPoints = isCorrect ? points : 0.0;
        List<SubmissionDetail> details = new ArrayList<>();
        if (!userSelectedIds.isEmpty()) {
            details = userSelectedIds.stream().map(selectedId ->
                    SubmissionDetail.builder()
                            .submission(submission)
                            .question(question)
                            .selectedAnswerId(selectedId)
                            .isCorrect(correctAnswerIds.contains(selectedId))
                            .pointsEarned(0.0)
                            .build()
            ).collect(Collectors.toList());
        }
        return  GradingResult.builder()
                .score(earnedPoints)
                .details(details)
                .build();
    }
}
