package com.ai.interviewpartner.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InterviewSession {

    private final String sessionId;
    private final String role;
    private final String topics;
    private String currentQuestion;
    private int questionCount;
    private boolean completed;
    private final List<String> questions;
    private final List<String> answers;

    public InterviewSession(String sessionId, String role, String topics) {
        this.sessionId = sessionId;
        this.role = role;
        this.topics = topics;
        this.questions = new ArrayList<>();
        this.answers = new ArrayList<>();
    }

    public void addQuestion(String question) {
        this.currentQuestion = question;
        this.questions.add(question);
        this.questionCount++;
    }

    public void addAnswer(String answer) {
        this.answers.add(answer);
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getRole() {
        return role;
    }

    public String getTopics() {
        return topics;
    }

    public String getCurrentQuestion() {
        return currentQuestion;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void complete() {
        this.completed = true;
    }

    public List<String> getQuestions() {
        return Collections.unmodifiableList(questions);
    }

    public List<String> getAnswers() {
        return Collections.unmodifiableList(answers);
    }
}
