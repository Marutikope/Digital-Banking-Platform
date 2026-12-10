const loginForm = document.getElementById("loginForm");

loginForm.addEventListener("submit", function(event) {

    event.preventDefault();

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    const loginData = {
        email: email,
        password: password
    };

    fetch("/api/auth/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(loginData)
    })

    .then(response => {

        console.log("Login status:", response.status);

        if (!response.ok) {
            throw new Error("Login failed");
        }

        return response.text();
    })

    .then(token => {

        console.log("JWT:", token);

        localStorage.setItem("jwtToken", token);

        const payload = JSON.parse(atob(token.split(".")[1]));

        console.log("JWT payload:", payload);

        const role = payload.role;

        console.log("User role:", role);

        if (role === "ADMIN") {

            window.location.href = "/admin-dashboard.html";

        } else if (role === "CUSTOMER") {

            window.location.href = "/banking-home.html";

        } else {

            document.getElementById("message").textContent =
                "Unknown user role";
        }
    })

    .catch(error => {

        console.error("Login error:", error);

        document.getElementById("message").textContent =
            "Invalid email or password";
    });
});