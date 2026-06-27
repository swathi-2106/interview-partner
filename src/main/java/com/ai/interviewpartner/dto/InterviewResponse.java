package com.ai.interviewpartner.dto;

public class InterviewResponse {

    private Long sessionId;
    private String question;
    private boolean limitReached;
    private String message;
    private int questionsUsedToday;
    private int dailyLimit;

    public InterviewResponse(Long sessionId, String question, boolean limitReached, String message, int questionsUsedToday, int dailyLimit) {
        this.sessionId = sessionId;
        this.question = question;
        this.limitReached = limitReached;
        this.message = message;
        this.questionsUsedToday = questionsUsedToday;
        this.dailyLimit = dailyLimit;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public String getQuestion() {
        return question;
    }

    public boolean isLimitReached() {
        return limitReached;
    }

    public String getMessage() {
        return message;
    }

    public int getQuestionsUsedToday() {
        return questionsUsedToday;
    }

    public int getDailyLimit() {
        return dailyLimit;
    }
}
