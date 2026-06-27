package com.ai.interviewpartner.controller;

import com.ai.interviewpartner.dto.InterviewAnswerRequest;
import com.ai.interviewpartner.dto.InterviewAnswerResponse;
import com.ai.interviewpartner.dto.InterviewStartRequest;
import com.ai.interviewpartner.dto.InterviewStartResponse;
import com.ai.interviewpartner.service.InterviewService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/interview")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @PostMapping("/start")
    public InterviewStartResponse startInterview(@RequestBody InterviewStartRequest request) {
        return interviewService.startInterview(request);
    }

    @PostMapping("/answer")
    public InterviewAnswerResponse submitAnswer(@RequestBody InterviewAnswerRequest request) {
        return interviewService.submitAnswer(request);
    }
}
