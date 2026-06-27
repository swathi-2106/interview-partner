CREATE DATABASE IF NOT EXISTS interview_partner_db;

USE interview_partner_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_users_email (email)
);

CREATE TABLE IF NOT EXISTS interview_sessions (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    topic VARCHAR(80),
    status VARCHAR(20) NOT NULL,
    started_at DATETIME NOT NULL,
    ended_at DATETIME,
    PRIMARY KEY (id),
    KEY idx_interview_sessions_user_id (user_id),
    CONSTRAINT fk_interview_sessions_user
        FOREIGN KEY (user_id) REFERENCES users (id)
);

CREATE TABLE IF NOT EXISTS interview_exchanges (
    id BIGINT NOT NULL AUTO_INCREMENT,
    session_id BIGINT NOT NULL,
    question_text TEXT NOT NULL,
    answer_text TEXT,
    question_at DATETIME NOT NULL,
    answered_at DATETIME,
    PRIMARY KEY (id),
    KEY idx_interview_exchanges_session_id (session_id),
    CONSTRAINT fk_interview_exchanges_session
        FOREIGN KEY (session_id) REFERENCES interview_sessions (id)
);

CREATE TABLE IF NOT EXISTS interview_feedback (
    id BIGINT NOT NULL AUTO_INCREMENT,
    session_id BIGINT NOT NULL,
    overall_score INT,
    topic_score INT,
    technical_score INT,
    communication_score INT,
    confidence_score INT,
    strengths TEXT,
    weaknesses TEXT,
    suggestions TEXT,
    areas_to_improve TEXT,
    interview_summary TEXT,
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_interview_feedback_session_id (session_id),
    CONSTRAINT fk_interview_feedback_session
        FOREIGN KEY (session_id) REFERENCES interview_sessions (id)
);

CREATE TABLE IF NOT EXISTS daily_interview_counts (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    interview_date DATE NOT NULL,
    question_count INT NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_daily_user_date (user_id, interview_date),
    CONSTRAINT fk_daily_interview_counts_user
        FOREIGN KEY (user_id) REFERENCES users (id)
);
