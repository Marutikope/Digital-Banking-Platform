
const accountForm = document.getElementById("accountForm");

accountForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const accountType = document.getElementById("accountType").value;
    const bankName = document.getElementById("bankName").value;
    const balance = Number(document.getElementById("balance").value);

    const accountData = {
        accountType: accountType,
        bankName: bankName,
        balance: balance
    };

    const token = localStorage.getItem("jwtToken");

    if (!token) {
        alert("Please login first");
        window.location.href = "/login.html";
        return;
    }

    const response = await fetch("/api/accounts/create", {

        method: "POST",

        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token
        },

        body: JSON.stringify(accountData)
    });

    if (response.ok) {

        const account = await response.json();

        localStorage.setItem("account", JSON.stringify(account));

        window.location.href = "/account-details.html";

    } else {

        alert("Account creation failed");
    }
});
