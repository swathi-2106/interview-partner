package com.ai.interviewpartner.dto;

import com.ai.interviewpartner.entity.InterviewFeedback;

public class FeedbackResponse {

    private Integer overallScore;
    private Integer topicScore;
    private Integer technicalScore;
    private Integer communicationScore;
    private Integer confidenceScore;
    private String strengths;
    private String weaknesses;
    private String suggestions;
    private String areasToImprove;
    private String interviewSummary;

    public static FeedbackResponse from(InterviewFeedback feedback) {
        FeedbackResponse response = new FeedbackResponse();
        response.setOverallScore(feedback.getOverallScore());
        response.setTopicScore(feedback.getTopicScore());
        response.setTechnicalScore(feedback.getTechnicalScore());
        response.setCommunicationScore(feedback.getCommunicationScore());
        response.setConfidenceScore(feedback.getConfidenceScore());
        response.setStrengths(feedback.getStrengths());
        response.setWeaknesses(feedback.getWeaknesses());
        response.setSuggestions(feedback.getSuggestions());
        response.setAreasToImprove(feedback.getAreasToImprove());
        response.setInterviewSummary(feedback.getInterviewSummary());
        return response;
    }

    public Integer getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(Integer overallScore) {
        this.overallScore = overallScore;
    }

    public Integer getTopicScore() {
        return topicScore;
    }

    public void setTopicScore(Integer topicScore) {
        this.topicScore = topicScore;
    }

    public Integer getTechnicalScore() {
        return technicalScore;
    }

    public void setTechnicalScore(Integer technicalScore) {
        this.technicalScore = technicalScore;
    }

    public Integer getCommunicationScore() {
        return communicationScore;
    }

    public void setCommunicationScore(Integer communicationScore) {
        this.communicationScore = communicationScore;
    }

    public Integer getConfidenceScore() {
        return confidenceScore;
    }

    public void setConfidenceScore(Integer confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    public String getStrengths() {
        return strengths;
    }

    public void setStrengths(String strengths) {
        this.strengths = strengths;
    }

    public String getWeaknesses() {
        return weaknesses;
    }

    public void setWeaknesses(String weaknesses) {
        this.weaknesses = weaknesses;
    }

    public String getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(String suggestions) {
        this.suggestions = suggestions;
    }

    public String getAreasToImprove() {
        return areasToImprove;
    }

    public void setAreasToImprove(String areasToImprove) {
        this.areasToImprove = areasToImprove;
    }

    public String getInterviewSummary() {
        return interviewSummary;
    }

    public void setInterviewSummary(String interviewSummary) {
        this.interviewSummary = interviewSummary;
    }
}
