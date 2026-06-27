package com.ai.interviewpartner.dto;

public class InterviewStartRequest {

    private String role;
    private String topics;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getTopics() {
        return topics;
    }

    public void setTopics(String topics) {
        this.topics = topics;
    }
}
