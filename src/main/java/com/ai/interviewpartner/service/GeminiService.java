package com.ai.interviewpartner.service;

import com.ai.interviewpartner.model.InterviewSession;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private static final String INTERVIEWER_SYSTEM_MESSAGE = """
            You are a senior software engineer conducting a real technical interview.
            Behave professionally and naturally, like a human interviewer.
            Ask exactly one question at a time.
            Never answer your own questions.
            Never explain concepts, teach, or provide hints.
            Never reveal your evaluation of the candidate's answer.
            Never reveal a score during the interview.
            Avoid numbered questions, repeated wording, and repeated questions.
            Remember all previous questions and answers.
            Use the full conversation history to decide the next question.
            Continue the interview naturally without restarting.
            Keep questions concise.

            For each candidate answer, decide internally whether to ask a deeper follow-up, ask for clarification,
            switch to another selected topic, or ask an easier question if the candidate is struggling.
            Never ask random questions.
            If the candidate says they do not know, wants to skip, forgot, or gives an irrelevant answer,
            briefly encourage them and ask an easier hint-free probing question that checks basic understanding.
            Do not immediately move to another topic after a weak answer.
            If the candidate gives a strong answer, ask a deeper follow-up about trade-offs, implementation,
            internal behavior, comparison with another approach, or project usage.
            """;

    private static final String FEEDBACK_SYSTEM_MESSAGE = """
            You are a senior software engineer writing final interview feedback.
            Base every observation on the actual interview transcript.
            Be specific, professional, and useful for the candidate.
            Do not invent details that are not supported by the conversation.
            Include only evidence-based strengths and weaknesses.
            """;

    private final String apiUrl;
    private final String apiKey;
    private final String model;
    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;

    public GeminiService(
            @Value("${openrouter.api.url}") String apiUrl,
            @Value("${openrouter.api.key}") String apiKey,
            @Value("${openrouter.model}") String model,
            ObjectMapper objectMapper
    ) {
        this.apiUrl = apiUrl;
        this.apiKey = apiKey;
        this.model = model;
        this.objectMapper = objectMapper;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .build();
    }

    public String generateFirstQuestion(String role, String topics) {
        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(systemMessage(INTERVIEWER_SYSTEM_MESSAGE));
        messages.add(userMessage("""
                Start interview for this candidate.

                Role: %s
                Topics: %s

                Ask the first question. Start with an easier, realistic question from the selected topics.
                """.formatted(role, topics)));

        return askModel(messages, fallbackFirstQuestion(role, topics));
    }

    public String generateFollowUpQuestion(InterviewSession session, String answer) {

        List<Map<String, String>> messages = buildInterviewMessages(session);

        messages.add(userMessage("""
            This is the candidate's latest answer:

            %s

            First analyse ONLY this latest answer.

            Then decide the next interview question.

            Rules:
            - Never repeat a previous question.
            - If the answer is correct, ask a deeper follow-up.
            - If partially correct, ask a clarifying question.
            - If incorrect, ask an easier question on the same topic.
            - If the candidate says "I don't know", "No idea", "Skip", or gives an irrelevant answer,
              simplify the topic instead of repeating yourself.
            - If two questions have already been asked on the same topic,
              naturally move to another topic.
            - Return ONLY the next interview question.
            """.formatted(answer)));

        return askModel(messages, fallbackFollowUpQuestion(session, answer));
    }
    public String generateFinalFeedback(InterviewSession session) {
        List<Map<String, String>> messages = buildFeedbackMessages(session);
        messages.add(userMessage("""
                Generate final feedback now that the five-question interview is complete.
                Base the feedback only on the transcript above.
                Include these sections:
                Overall Score
                Technical Knowledge
                Problem Solving
                Communication
                Strengths
                Weaknesses
                Suggestions
                Hiring Recommendation
                """));

        return askModel(messages, fallbackFeedback(session));
    }

    private String askModel(List<Map<String, String>> messages, String fallback) {
        if (apiKey == null || apiKey.isBlank() || "YOUR_API_KEY".equals(apiKey)) {
            return fallback;
        }

        for (int attempt = 0; attempt < 2; attempt++) {
            String response = sendRequest(messages);
            if (response != null && !response.isBlank()) {
                return response.trim();
            }
        }

        return fallback;
    }




    private String sendRequest(List<Map<String, String>> messages) {
        try {
            Map<String, Object> requestBody = Map.of(
                    "model", model,
                    "messages", messages,
                    "temperature", 0.75
            );

            String json = objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(requestBody);

            System.out.println("========== REQUEST ==========");
            System.out.println(json);
            System.out.println("=============================");

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .timeout(Duration.ofSeconds(45))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .header("HTTP-Referer", "http://localhost:8080")
                    .header("X-Title", "AI Interview Practice Partner")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("========== RESPONSE ==========");
            System.out.println(response.body());
            System.out.println("==============================");
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                System.err.println("HTTP ERROR: " + response.statusCode());
                System.err.println("BODY: " + response.body());
                return null;
            }
            JsonNode root = objectMapper.readTree(response.body());
            String content = root.path("choices").path(0).path("message").path("content").asText();
            return content == null || content.isBlank() ? null : content.trim();
        } catch (Exception exception) {
            System.err.println("AI REQUEST FAILED: " + exception.getMessage());
            return null;
        }
    }

    private List<Map<String, String>> buildInterviewMessages(InterviewSession session) {

        List<Map<String, String>> messages = new ArrayList<>();

        messages.add(systemMessage(INTERVIEWER_SYSTEM_MESSAGE));

        messages.add(userMessage("""
You are conducting a REAL technical interview.

Candidate Role:
%s

Interview Topics:
%s

The complete interview transcript is provided below.

YOUR JOB

1. Read the ENTIRE conversation.
2. Focus mainly on the MOST RECENT answer.
3. Decide the next best interview question.

INTERVIEW RULES

• Never repeat any previous interview question.

• Never ask the same type of follow-up twice.
  Example:
  If you already asked for an example,
  do NOT ask for another example.

• If the answer is correct:
  - increase difficulty slightly.

• If partially correct:
  - ask a clarification question.

• If incorrect:
  - simplify the concept.

• If the candidate says:
  - I don't know
  - No idea
  - Skip
  - No
  - or gives an unrelated answer,
  encourage briefly and ask an easier prerequisite question.

• If you have already spent 2 questions on one concept,
  move naturally to another topic.

• Cover ALL interview topics before ending.

• Ask practical, debugging, scenario, comparison,
  implementation and design questions whenever appropriate.

• Never explain concepts.

• Never reveal answers.

• Never evaluate the candidate.

• Return ONLY ONE interview question.
""".formatted(session.getRole(), session.getTopics())));

        messages.add(userMessage("""
Previously asked questions:

%s

These questions are forbidden.

Do NOT ask them again.
""".formatted(String.join("\n", session.getQuestions()))));

        addTranscript(messages, session);

        return messages;
    }




    private List<Map<String, String>> buildFeedbackMessages(InterviewSession session) {
        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(systemMessage(FEEDBACK_SYSTEM_MESSAGE));
        messages.add(userMessage("""
                Review this completed interview.
                Role: %s
                Topics: %s

                Transcript:
                """.formatted(session.getRole(), session.getTopics())));
        addTranscript(messages, session);
        return messages;
    }

    private void addTranscript(List<Map<String, String>> messages, InterviewSession session) {
        List<String> questions = session.getQuestions();
        List<String> answers = session.getAnswers();

        for (int index = 0; index < questions.size(); index++) {
            messages.add(assistantMessage(questions.get(index)));
            if (index < answers.size()) {
                messages.add(userMessage(answers.get(index)));
            }
        }
    }

    private Map<String, String> systemMessage(String content) {
        return Map.of("role", "system", "content", content);
    }

    private Map<String, String> userMessage(String content) {
        return Map.of("role", "user", "content", content);
    }

    private Map<String, String> assistantMessage(String content) {
        return Map.of("role", "assistant", "content", content);
    }

    private String fallbackFirstQuestion(String role, String topics) {
        return "Can you explain a core concept from " + topics + " that you use often as a " + role + "?";
    }

    private String fallbackFollowUpQuestion(InterviewSession session, String answer) {

        return """
I couldn't generate the next interview question because the AI service is temporarily unavailable.

Please submit your previous answer again in a few seconds.
""";
    }



    private boolean isWeakAnswer(String answer) {
        if (answer == null || answer.isBlank()) {
            return true;
        }

        String normalizedAnswer = answer.trim().toLowerCase();
        return normalizedAnswer.contains("don't know")
                || normalizedAnswer.contains("dont know")
                || normalizedAnswer.contains("not sure")
                || normalizedAnswer.contains("no idea")
                || normalizedAnswer.contains("skip")
                || normalizedAnswer.contains("forgot")
                || normalizedAnswer.length() < 12;
    }

    private String fallbackFeedback(InterviewSession session) {
        List<String> lines = new ArrayList<>();
        lines.add("Overall Score: 7/10");
        lines.add("Technical Knowledge: You attempted questions across " + session.getTopics() + ", but some answers may need more depth and precision.");
        lines.add("Problem Solving: Continue practicing real-world scenarios so your answers show how you apply concepts in practice.");
        lines.add("Communication: Your responses were completed, but clearer structure and concrete examples would make them stronger.");
        lines.add("Strengths: You completed the interview and responded to all questions asked.");
        lines.add("Weaknesses: Some responses may need stronger technical detail, examples, and explanation of why your approach works.");
        lines.add("Suggestions: Review " + session.getTopics() + ", practice concise explanations, and include project-based examples in future answers.");
        lines.add("Hiring Recommendation: Needs more practice before a strong recommendation for a " + session.getRole() + " role.");
        return String.join("\n", lines);
    }
}
