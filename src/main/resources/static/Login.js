let isLogin = true;
console.log("JS loaded");

function toggleForm() {
    isLogin = !isLogin;
    const title = document.getElementById('form-title');
    const btn = document.getElementById('submit-btn');
    const confirmGroup = document.getElementById('confirm-pass-group');
    const toggleP = document.getElementById('toggle-p');

    if (isLogin) {
        title.innerText = "Welcome Back";
        btn.innerText = "Sign In";
        confirmGroup.style.display = "none";
        confirmGroup.style.opacity = "0";
        toggleP.innerHTML = 'New here? <span onclick="toggleForm()">Create Account</span>';
    } else {
        title.innerText = "Join the Club";
        btn.innerText = "Register";
        confirmGroup.style.display = "block";
        setTimeout(() => {
            confirmGroup.style.opacity = "1";
            confirmGroup.style.transform = "translateY(0)";
        }, 10);
        toggleP.innerHTML = 'Already a member? <span onclick="toggleForm()">Sign In</span>';
    }
}

const wait = ms => new Promise(res => setTimeout(res, ms));

document.getElementById('authForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const u = document.getElementById("username").value;
    const p = document.getElementById("password").value;

    // 1. Το URL είναι πλέον "καθαρό"
    const url = "http://localhost:8080/api/login";

    try {
        // 2. Ρυθμίζουμε το fetch να κάνει POST
        const response = await fetch(url, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            // 3. Στέλνουμε τα δεδομένα στο body ως JSON
            body: JSON.stringify({
                name: u,
                password: p,
                isLogin: isLogin
            })
        });

        const text = await response.text();
        console.log("Response from server:", text);

        if (text.includes("Success")) {
            window.location.href = "/index.html";
        }
        else if (text.includes("Username already exists")) {
            alert("Username already taken! Try another one.");
        }
        else {
            if (isLogin) {
                alert("Username or Password is incorrect!");
            } else {
                alert("Server Error: " + text);
            }
        }
    } catch (error) {
        console.error("Error:", error);
        alert("Connection failed. Make sure Spring Boot is running!");
    }
});