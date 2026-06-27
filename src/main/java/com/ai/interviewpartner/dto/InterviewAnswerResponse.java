package com.ai.interviewpartner.dto;

public class InterviewAnswerResponse {

    private boolean interviewCompleted;
    private String message;

    public InterviewAnswerResponse(boolean interviewCompleted, String message) {
        this.interviewCompleted = interviewCompleted;
        this.message = message;
    }

    public boolean isInterviewCompleted() {
        return interviewCompleted;
    }

    public String getMessage() {
        return message;
    }
}
