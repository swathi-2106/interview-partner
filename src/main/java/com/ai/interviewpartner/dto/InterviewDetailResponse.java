package com.ai.interviewpartner.dto;

import com.ai.interviewpartner.entity.InterviewSession;
import java.time.LocalDateTime;
import java.util.List;

public class InterviewDetailResponse {

    private Long id;
    private String topic;
    private String status;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private List<InterviewExchangeResponse> exchanges;
    private FeedbackResponse feedback;

    public static InterviewDetailResponse from(
            InterviewSession session,
            List<InterviewExchangeResponse> exchanges,
            FeedbackResponse feedback
    ) {
        InterviewDetailResponse response = new InterviewDetailResponse();
        response.setId(session.getId());
        response.setTopic(session.getTopic());
        response.setStatus(session.getStatus());
        response.setStartedAt(session.getStartedAt());
        response.setEndedAt(session.getEndedAt());
        response.setExchanges(exchanges);
        response.setFeedback(feedback);
        return response;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(LocalDateTime endedAt) {
        this.endedAt = endedAt;
    }

    public List<InterviewExchangeResponse> getExchanges() {
        return exchanges;
    }

    public void setExchanges(List<InterviewExchangeResponse> exchanges) {
        this.exchanges = exchanges;
    }

    public FeedbackResponse getFeedback() {
        return feedback;
    }

    public void setFeedback(FeedbackResponse feedback) {
        this.feedback = feedback;
    }
}
