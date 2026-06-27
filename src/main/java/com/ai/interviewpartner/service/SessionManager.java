package com.ai.interviewpartner.service;

import com.ai.interviewpartner.model.InterviewSession;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class SessionManager {

    private final Map<String, InterviewSession> sessions = new ConcurrentHashMap<>();

    public InterviewSession createSession(String role, String topics) {
        String sessionId = UUID.randomUUID().toString();
        InterviewSession session = new InterviewSession(sessionId, role, topics);
        sessions.put(sessionId, session);
        return session;
    }

    public Optional<InterviewSession> findSession(String sessionId) {
        if (sessionId == null || sessionId.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(sessions.get(sessionId));
    }
}
