package com.example.AIMath.modules.question.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AIQuestionResponse {
    String questionType;
    @JsonProperty("questionContent")
    String content;
    @JsonProperty("detailAnswer")
    String explanation;
    @JsonProperty("imgUrl")
    String contentUrl;
    @JsonProperty("choiceAnswers")
    List<AIQuestionResponse> choiceAnswers;
    @JsonProperty("fillAnswers")
    private List<AIFillBlankAnswerResponse> fillAnswers;
}
