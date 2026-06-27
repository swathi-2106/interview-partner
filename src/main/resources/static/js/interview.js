let activeSessionId = null;
let interviewCompleted = false;

function addMessage(type, message) {
    const chatLog = document.querySelector("#chatLog");
    const messageElement = document.createElement("div");
    messageElement.className = `chat-message ${type}`;
    messageElement.textContent = message;
    chatLog.appendChild(messageElement);
    chatLog.scrollTop = chatLog.scrollHeight;
}

function setStatus(message, isError = false) {
    const status = document.querySelector("#statusMessage");
    status.textContent = message;
    status.className = isError ? "message error" : "message success";
}

function setAnswerEnabled(enabled) {
    document.querySelector("#answerInput").disabled = !enabled;
    document.querySelector("#submitAnswerButton").disabled = !enabled;
}

async function startInterview() {
    const role = document.querySelector("#role").value;
    const topics = document.querySelector("#topics").value.trim();
    const startButton = document.querySelector("#startInterviewButton");

    setStatus("");
    startButton.disabled = true;
    document.querySelector("#feedbackContent").textContent = "";
    document.querySelector("#feedbackPanel").classList.remove("visible");

    try {
        const response = await fetch("/api/interview/start", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ role, topics })
        });

        if (!response.ok) {
            throw new Error("Unable to start interview.");
        }

        const data = await response.json();
        activeSessionId = data.sessionId;
        interviewCompleted = false;
        document.querySelector("#chatLog").innerHTML = "";
        addMessage("ai", data.question);
        setAnswerEnabled(true);
        setStatus("Interview started.");
    } catch (error) {
        setStatus(error.message, true);
        startButton.disabled = false;
    }
}

async function submitAnswer() {
    if (!activeSessionId || interviewCompleted) {
        return;
    }

    const answerInput = document.querySelector("#answerInput");
    const answer = answerInput.value.trim();
    if (!answer) {
        setStatus("Please type your answer.", true);
        return;
    }

    addMessage("user", answer);
    answerInput.value = "";
    setAnswerEnabled(false);
    setStatus("Submitting answer...");

    try {
        const response = await fetch("/api/interview/answer", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                sessionId: activeSessionId,
                answer
            })
        });

        if (!response.ok) {
            throw new Error("Unable to submit answer.");
        }

        const data = await response.json();
        if (data.interviewCompleted) {
            interviewCompleted = true;
            addMessage("ai", "Interview completed. Review your feedback below.");
            document.querySelector("#feedbackContent").textContent = data.message;
            document.querySelector("#feedbackPanel").classList.add("visible");
            setStatus("Interview completed.");
            document.querySelector("#startInterviewButton").disabled = false;
            return;
        }

        addMessage("ai", data.message);
        setAnswerEnabled(true);
        setStatus("Next question ready.");
    } catch (error) {
        setStatus(error.message, true);
        setAnswerEnabled(true);
    }
}

document.addEventListener("DOMContentLoaded", () => {
    document.querySelector("#startInterviewButton").addEventListener("click", startInterview);
    document.querySelector("#submitAnswerButton").addEventListener("click", submitAnswer);
    document.querySelector("#answerInput").addEventListener("keydown", (event) => {
        if (event.key === "Enter" && event.ctrlKey) {
            submitAnswer();
        }
    });
});
