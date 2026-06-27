package com.ai.interviewpartner.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "interview_exchanges")
public class InterviewExchange {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false)
    private InterviewSession session;

    @Lob
    @Column(name = "question_text", nullable = false)
    private String questionText;

    @Lob
    @Column(name = "answer_text")
    private String answerText;

    @Column(name = "question_at", nullable = false)
    private LocalDateTime questionAt;

    @Column(name = "answered_at")
    private LocalDateTime answeredAt;

    protected InterviewExchange() {
    }

    public InterviewExchange(InterviewSession session, String questionText) {
        this.session = session;
        this.questionText = questionText;
        this.questionAt = LocalDateTime.now();
    }

    public void answer(String answerText) {
        this.answerText = answerText;
        this.answeredAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getAnswerText() {
        return answerText;
    }

    public LocalDateTime getQuestionAt() {
        return questionAt;
    }

    public LocalDateTime getAnsweredAt() {
        return answeredAt;
    }
}
