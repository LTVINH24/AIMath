package com.example.AIMath.modules.submission.service.grading;

import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.questionfillblank.entity.QuestionFillBlankAnswer;
import com.example.AIMath.modules.submission.dto.GradingResult;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.dto.FillBlankSubmission;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class FillBlankStrategy implements GradingStrategy {
    @Override
    public String getQuestionType() {
        return "FILL_BLANK";
    }

    @Override
    public GradingResult grade(Question question,SubmissionDetailRequest userAnswerRequest, Double points, Submission submission) {
        // Map blank index to correct answer text for easy lookup
        Map<Integer,String> correctAnswers = question.getQuestionFillBlankAnswers()
                .stream()
                .collect(Collectors.toMap(
                        QuestionFillBlankAnswer::getBlankIndex,
                        ans -> ans.getAnswerText().trim().toLowerCase()
                ));

        List<SubmissionDetail> details = new ArrayList<>();
        int correctCount = 0;

        List<FillBlankSubmission> userBlankAnswers = userAnswerRequest.getFillBlank();
        if (userBlankAnswers == null) {
            userBlankAnswers = Collections.emptyList();
        }

        for (FillBlankSubmission request : userBlankAnswers) {
            String userAnswerText = (request.getAnswerText() == null) ? "" : request.getAnswerText().trim().toLowerCase();
            String correctAnswerText = correctAnswers.get(request.getBlankIndex());
            boolean isCorrect = false;
            if (correctAnswerText != null) {
                if (userAnswerText.equals(correctAnswerText)) {
                    isCorrect = true;
                    correctCount++;
                }
            }
            details.add(SubmissionDetail.builder()
                    .submission(submission)
                    .question(question)
                    .blankIndex(request.getBlankIndex())
                    .answerText(request.getAnswerText())
                    .isCorrect(isCorrect)
                    .pointsEarned(0.0)
                    .build());
        }

        double earnedPoints = correctCount == correctAnswers.size() ? points : 0.0;

        return  GradingResult.builder()
                .score(earnedPoints)
                .details(details)
                .build();
        }
    }

