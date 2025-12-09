package com.example.AIMath.modules.submission.service.grading;

import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.submission.dto.GradingResult;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class MatchingStrategy implements GradingStrategy {
    @Override
    public String getQuestionType() {
        return "MATCHING";
    }

    @Override
    public GradingResult grade(Question question, List<SubmissionDetailRequest> userAnswers, Double points, Submission submission) {
        // Get all answers from the question in the database
        List<QuestionAnswer> dbAnswers = question.getQuestionAnswers();

        // Count total correct pairs in the database
        long totalPairs = dbAnswers.stream().filter(a -> Boolean.TRUE.equals(a.getIsCorrect())).count();

        int correctCount = 0;
        List<SubmissionDetail> details = new ArrayList<>();

        Set<Long> processedLeftIds = new HashSet<>();

        for (SubmissionDetailRequest req : userAnswers) {
            if (processedLeftIds.contains(req.getSelectedAnswerId())) {
                continue;
            }
            processedLeftIds.add(req.getSelectedAnswerId());
            QuestionAnswer left = findAnswer(dbAnswers, req.getSelectedAnswerId());
            QuestionAnswer right = findAnswer(dbAnswers, req.getMatchingAnswerId());
            boolean isPairCorrect = false;
            if (left != null && right != null && left.getMatchKey() != null) {
                if (left.getMatchKey().equals(right.getMatchKey())) {
                    isPairCorrect = true;
                    correctCount++;
                }
            }

            details.add(SubmissionDetail.builder()
                    .submission(submission)
                    .question(question)
                    .selectedAnswerId(req.getSelectedAnswerId())
                    .matchingAnswerId(req.getMatchingAnswerId())
                    .isCorrect(isPairCorrect)
                    .pointsEarned(0.0)
                    .build());
        }

        double earnedPoints = (correctCount == totalPairs) ? points : 0.0;

        return GradingResult.builder().score(earnedPoints).details(details).build();
    }

    private QuestionAnswer findAnswer(List<QuestionAnswer> questionAnswers, Long id){
        if(id == null) return null;
        return questionAnswers.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
