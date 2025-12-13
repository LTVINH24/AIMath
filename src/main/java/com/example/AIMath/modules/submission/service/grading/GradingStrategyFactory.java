package com.example.AIMath.modules.submission.service.grading;

import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import jakarta.annotation.PostConstruct;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class GradingStrategyFactory {
    private final List<GradingStrategy> strategies;
    private Map<String, GradingStrategy> strategyMap;
    @PostConstruct
    public void init(){
        strategyMap = strategies.stream()
                .collect(Collectors.toMap(GradingStrategy::getQuestionType, Function.identity()));
    }
    public GradingStrategy getStrategy(String questionType){
        GradingStrategy strategy = strategyMap.get(questionType);
        if(strategy == null){
            throw new AppException(ErrorCode.INVALID_QUESTION_TYPE);
        }
        return  strategy;
    }
}
