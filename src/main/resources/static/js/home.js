async function loadCurrentUser() {
    const response = await fetch("/api/auth/me");
    if (!response.ok) {
        window.location.href = "/login.html";
        return;
    }

    const user = await response.json();
    document.querySelector("#userName").textContent = user.name;
}

async function logout() {
    await fetch("/api/auth/logout", {
        method: "POST"
    });
    window.location.href = "/login.html";
}

document.addEventListener("DOMContentLoaded", () => {
    loadCurrentUser();
    document.querySelector("#logoutButton").addEventListener("click", logout);

    const startButton = document.querySelector(".start-button");
    if (startButton) {
        startButton.addEventListener("click", () => {
            window.location.href = "/interview.html";
        });
    }
});
