package com.ai.interviewpartner.dto;

public class InterviewStartResponse {

    private String sessionId;
    private String question;

    public InterviewStartResponse(String sessionId, String question) {
        this.sessionId = sessionId;
        this.question = question;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getQuestion() {
        return question;
    }
}
