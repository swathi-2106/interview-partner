async function submitAuthForm(form, endpoint, payloadBuilder) {
    const message = document.querySelector(".message");
    const button = form.querySelector("button[type='submit']");

    message.textContent = "";
    message.className = "message";
    button.disabled = true;

    try {
        const response = await fetch(endpoint, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payloadBuilder(new FormData(form)))
        });

        const data = await response.json();
        if (!response.ok || !data.success) {
            throw new Error(data.message || "Authentication failed.");
        }

        message.textContent = data.message;
        message.classList.add("success");
        window.location.href = "/home.html";
    } catch (error) {
        message.textContent = error.message;
        message.classList.add("error");
    } finally {
        button.disabled = false;
    }
}

document.addEventListener("DOMContentLoaded", () => {
    const loginForm = document.querySelector("#loginForm");
    const signupForm = document.querySelector("#signupForm");

    if (loginForm) {
        loginForm.addEventListener("submit", (event) => {
            event.preventDefault();
            submitAuthForm(loginForm, "/api/auth/login", (formData) => ({
                email: formData.get("email"),
                password: formData.get("password")
            }));
        });
    }

    if (signupForm) {
        signupForm.addEventListener("submit", (event) => {
            event.preventDefault();
            submitAuthForm(signupForm, "/api/auth/signup", (formData) => ({
                name: formData.get("name"),
                email: formData.get("email"),
                password: formData.get("password")
            }));
        });
    }
});
