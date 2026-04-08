let isLogin = true;

function toggleForm() {
    isLogin = !isLogin;
    document.getElementById('form-title').innerText = isLogin ? "Welcome Back" : "Join the Club";
    document.getElementById('submit-btn').innerText = isLogin ? "Sign In" : "Register";
    document.getElementById('confirm-pass-group').style.display = isLogin ? "none" : "block";
    document.getElementById('toggle-link').innerText = isLogin ? "Create Account" : "Back to Login";
}

document.getElementById('authForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const u = document.getElementById("username").value;
    const p = document.getElementById("password").value;
    const errorDiv = document.getElementById("error-message");

    if (!isLogin) {
        const cp = document.getElementById("confirm-password").value;
        if (p !== cp) {
            errorDiv.innerText = "❌ Passwords do not match!";
            errorDiv.style.display = "block";
            return;
        }
    }

    try {
        const response = await fetch("/api/login", {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({name: u, password: p, isLogin: isLogin})
        });

        const text = await response.text();

        if (text === "Success") {
            window.location.href = "/index";
        } else {
            errorDiv.innerText = "❌ " + text;
            errorDiv.style.display = "block";
        }
    } catch (error) {
        errorDiv.innerText = "📡 Connection Error!";
        errorDiv.style.display = "block";
    }
});