package com.ai.interviewpartner.service;

import com.ai.interviewpartner.dto.InterviewAnswerRequest;
import com.ai.interviewpartner.dto.InterviewAnswerResponse;
import com.ai.interviewpartner.dto.InterviewStartRequest;
import com.ai.interviewpartner.dto.InterviewStartResponse;
import com.ai.interviewpartner.model.InterviewSession;
import org.springframework.stereotype.Service;

@Service
public class InterviewService {

    private static final int MAX_QUESTIONS = 5;

    private final GeminiService geminiService;
    private final SessionManager sessionManager;

    public InterviewService(GeminiService geminiService, SessionManager sessionManager) {
        this.geminiService = geminiService;
        this.sessionManager = sessionManager;
    }

    public InterviewStartResponse startInterview(InterviewStartRequest request) {
        String role = clean(request.getRole());
        String topics = clean(request.getTopics());

        if (role.isBlank()) {
            throw new IllegalArgumentException("Role is required.");
        }
        if (topics.isBlank()) {
            throw new IllegalArgumentException("Topics are required.");
        }

        InterviewSession session = sessionManager.createSession(role, topics);
        String question = geminiService.generateFirstQuestion(role, topics);
        session.addQuestion(question);
        return new InterviewStartResponse(session.getSessionId(), question);
    }

    public InterviewAnswerResponse submitAnswer(InterviewAnswerRequest request) {
        InterviewSession session = sessionManager.findSession(request.getSessionId())
                .orElseThrow(() -> new IllegalArgumentException("Interview session was not found."));

        if (session.isCompleted()) {
            return new InterviewAnswerResponse(true, geminiService.generateFinalFeedback(session));
        }

        String answer = clean(request.getAnswer());
        if (answer.isBlank()) {
            throw new IllegalArgumentException("Answer is required.");
        }

        session.addAnswer(answer);

        if (session.getQuestionCount() >= MAX_QUESTIONS) {
            session.complete();
            String feedback = geminiService.generateFinalFeedback(session);
            return new InterviewAnswerResponse(true, feedback);
        }

        String nextQuestion = geminiService.generateFollowUpQuestion(session, answer);
        session.addQuestion(nextQuestion);
        return new InterviewAnswerResponse(false, nextQuestion);
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
