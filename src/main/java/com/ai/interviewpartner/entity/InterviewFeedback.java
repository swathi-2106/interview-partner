package com.ai.interviewpartner.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "interview_feedback")
public class InterviewFeedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false, unique = true)
    private InterviewSession session;

    @Column(name = "overall_score")
    private Integer overallScore;

    @Column(name = "topic_score")
    private Integer topicScore;

    @Column(name = "technical_score")
    private Integer technicalScore;

    @Column(name = "communication_score")
    private Integer communicationScore;

    @Column(name = "confidence_score")
    private Integer confidenceScore;

    @Lob
    private String strengths;

    @Lob
    private String weaknesses;

    @Lob
    private String suggestions;

    @Lob
    @Column(name = "areas_to_improve")
    private String areasToImprove;

    @Lob
    @Column(name = "interview_summary")
    private String interviewSummary;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    protected InterviewFeedback() {
    }

    public InterviewFeedback(InterviewSession session) {
        this.session = session;
        this.createdAt = LocalDateTime.now();
    }

    public void update(
            Integer overallScore,
            Integer topicScore,
            Integer technicalScore,
            Integer communicationScore,
            Integer confidenceScore,
            String strengths,
            String weaknesses,
            String suggestions,
            String areasToImprove,
            String interviewSummary
    ) {
        this.overallScore = overallScore;
        this.topicScore = topicScore;
        this.technicalScore = technicalScore;
        this.communicationScore = communicationScore;
        this.confidenceScore = confidenceScore;
        this.strengths = strengths;
        this.weaknesses = weaknesses;
        this.suggestions = suggestions;
        this.areasToImprove = areasToImprove;
        this.interviewSummary = interviewSummary;
    }

    public Integer getOverallScore() {
        return overallScore;
    }

    public Integer getTopicScore() {
        return topicScore;
    }

    public Integer getTechnicalScore() {
        return technicalScore;
    }

    public Integer getCommunicationScore() {
        return communicationScore;
    }

    public Integer getConfidenceScore() {
        return confidenceScore;
    }

    public String getStrengths() {
        return strengths;
    }

    public String getWeaknesses() {
        return weaknesses;
    }

    public String getSuggestions() {
        return suggestions;
    }

    public String getAreasToImprove() {
        return areasToImprove;
    }

    public String getInterviewSummary() {
        return interviewSummary;
    }
}
