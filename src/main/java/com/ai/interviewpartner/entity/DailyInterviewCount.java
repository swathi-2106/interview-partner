package com.ai.interviewpartner.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDate;

@Entity
@Table(
        name = "daily_interview_counts",
        uniqueConstraints = @UniqueConstraint(name = "uk_daily_user_date", columnNames = {"user_id", "interview_date"})
)
public class DailyInterviewCount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "interview_date", nullable = false)
    private LocalDate interviewDate;

    @Column(name = "question_count", nullable = false)
    private int questionCount;

    protected DailyInterviewCount() {
    }

    public DailyInterviewCount(User user, LocalDate interviewDate) {
        this.user = user;
        this.interviewDate = interviewDate;
        this.questionCount = 0;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    public void increment() {
        this.questionCount++;
    }
}
