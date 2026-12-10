function loadTransactions() {

    const token = localStorage.getItem("jwtToken");

    if (!token) {
        document.getElementById("message").innerText = "Please login first.";
        return;
    }

    fetch("/api/transactions/history", {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to load transaction history");
        }
        return response.json();
    })
    .then(transactions => {

        const tableBody = document.getElementById("transactionTableBody");

        tableBody.innerHTML = "";

        transactions.forEach(transaction => {

            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${transaction.id}</td>
                <td>${transaction.transactionReference || "-"}</td>
                <td>${transaction.type}</td>
                <td>${transaction.amount}</td>
                <td>${transaction.balanceAfter}</td>
                <td>${transaction.status}</td>
                <td>${transaction.description || "-"}</td>
                <td>${transaction.createdAt}</td>
                <td>${transaction.account.accountNumber}</td>
            `;

            tableBody.appendChild(row);
        });

        document.getElementById("message").innerText =
            transactions.length === 0 ? "No transactions found." : "";
    })
    .catch(error => {

        console.error(error);

        document.getElementById("message").innerText =
            "Unable to load transaction history.";
    });
}

loadTransactions();