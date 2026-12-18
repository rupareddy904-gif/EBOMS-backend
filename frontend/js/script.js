
document.getElementById("loginForm").addEventListener("submit", function(event) {

    event.preventDefault();

    let username = document.getElementById("username").value;
    let password = document.getElementById("password").value;

    let message = document.getElementById("loginMessage");

    if (username === "Rupa" && password === "12345") {

        alert("Login Successful!");

        // Redirect to Dashboard page
        window.location.href = "dashboard.html";

    } else {

        // Display error message
        message.innerHTML = "✕ Invalid Username or Password";

        message.className = "error";

    }

});
