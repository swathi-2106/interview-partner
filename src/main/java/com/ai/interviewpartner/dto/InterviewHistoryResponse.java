package com.ai.interviewpartner.dto;

import com.ai.interviewpartner.entity.InterviewSession;
import java.time.LocalDateTime;

public class InterviewHistoryResponse {

    private Long id;
    private String topic;
    private String status;
    private LocalDateTime interviewDate;
    private Integer overallScore;

    public InterviewHistoryResponse(Long id, String topic, String status, LocalDateTime interviewDate, Integer overallScore) {
        this.id = id;
        this.topic = topic;
        this.status = status;
        this.interviewDate = interviewDate;
        this.overallScore = overallScore;
    }

    public static InterviewHistoryResponse from(InterviewSession session) {
        Integer score = session.getFeedback() == null ? null : session.getFeedback().getOverallScore();
        return new InterviewHistoryResponse(session.getId(), session.getTopic(), session.getStatus(), session.getStartedAt(), score);
    }

    public Long getId() {
        return id;
    }

    public String getTopic() {
        return topic;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getInterviewDate() {
        return interviewDate;
    }

    public Integer getOverallScore() {
        return overallScore;
    }
}
