package com.ai.interviewpartner.dto;

public class DailyLimitResponse {

    private int questionsUsedToday;
    private int dailyLimit;
    private boolean limitReached;

    public DailyLimitResponse(int questionsUsedToday, int dailyLimit) {
        this.questionsUsedToday = questionsUsedToday;
        this.dailyLimit = dailyLimit;
        this.limitReached = questionsUsedToday >= dailyLimit;
    }

    public int getQuestionsUsedToday() {
        return questionsUsedToday;
    }

    public int getDailyLimit() {
        return dailyLimit;
    }

    public boolean isLimitReached() {
        return limitReached;
    }
}
