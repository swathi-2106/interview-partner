package com.ai.interviewpartner.dto;

import com.ai.interviewpartner.entity.InterviewExchange;
import java.time.LocalDateTime;

public class InterviewExchangeResponse {

    private Long id;
    private String question;
    private String answer;
    private LocalDateTime questionAt;
    private LocalDateTime answeredAt;

    public static InterviewExchangeResponse from(InterviewExchange exchange) {
        InterviewExchangeResponse response = new InterviewExchangeResponse();
        response.setId(exchange.getId());
        response.setQuestion(exchange.getQuestionText());
        response.setAnswer(exchange.getAnswerText());
        response.setQuestionAt(exchange.getQuestionAt());
        response.setAnsweredAt(exchange.getAnsweredAt());
        return response;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public LocalDateTime getQuestionAt() {
        return questionAt;
    }

    public void setQuestionAt(LocalDateTime questionAt) {
        this.questionAt = questionAt;
    }

    public LocalDateTime getAnsweredAt() {
        return answeredAt;
    }

    public void setAnsweredAt(LocalDateTime answeredAt) {
        this.answeredAt = answeredAt;
    }
}
