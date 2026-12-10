const API_URL = "http://localhost:8089/api/admin/transactions";


async function loadTransactions() {

    try {

        const token = localStorage.getItem("jwtToken");

        console.log("JWT token:", token);

        const response = await fetch(API_URL, {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token,
                "Content-Type": "application/json"
            }
        });

        if (response.status === 403) {
            alert("Access denied. Admin only.");
            return;
        }

        if (!response.ok) {
            throw new Error("Failed to load transactions");
        }

        const transactions = await response.json();

        displayTransactions(transactions);

    } catch (error) {

        console.error(error);
        alert("Unable to load transactions");

    }
}


function displayTransactions(transactions) {

    const tableBody =
        document.getElementById("transactionTableBody");

    tableBody.innerHTML = "";

    transactions.forEach(transaction => {

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${transaction.id}</td>

            <td>${transaction.transactionReference}</td>

            <td>
                ${transaction.account
                    ? transaction.account.accountNumber
                    : "N/A"
                }
            </td>

            <td>${transaction.type}</td>

            <td>${transaction.amount}</td>

            <td>${transaction.balanceAfter}</td>

            <td>${transaction.status}</td>

            <td>${transaction.description || "N/A"}</td>

            <td>${transaction.createdAt}</td>

            <td>
                <button onclick="viewTransaction(${transaction.id})">
                    View
                </button>
            </td>
        `;

        tableBody.appendChild(row);

    });
}


async function viewTransaction(id) {

    const token = localStorage.getItem("jwtToken");

    const response = await fetch(`${API_URL}/${id}`, {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token,
            "Content-Type": "application/json"
        }
    });

    if (!response.ok) {

        alert("Transaction not found");

        return;
    }

    const transaction = await response.json();

    alert(
        "ID: " + transaction.id +
        "\nReference: " + transaction.transactionReference +
        "\nType: " + transaction.type +
        "\nAmount: " + transaction.amount +
        "\nBalance After: " + transaction.balanceAfter +
        "\nStatus: " + transaction.status +
        "\nDescription: " + transaction.description +
        "\nCreated At: " + transaction.createdAt
    );
}


async function filterTransactions() {

    const accountId =
        document.getElementById("accountId").value;

    const fromDate =
        document.getElementById("fromDate").value;

    const toDate =
        document.getElementById("toDate").value;


    if (!accountId || !fromDate || !toDate) {

        alert("Please enter Account ID, From date and To date");

        return;
    }


    const token = localStorage.getItem("jwtToken");


    const url =
        `${API_URL}/filter` +
        `?accountId=${accountId}` +
        `&from=${encodeURIComponent(fromDate)}` +
        `&to=${encodeURIComponent(toDate)}`;


    try {

        const response = await fetch(url, {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token,
                "Content-Type": "application/json"
            }
        });


        if (response.status === 403) {

            alert("Access denied. Admin only.");

            return;
        }


        if (!response.ok) {

            throw new Error("Failed to filter transactions");
        }


        const transactions = await response.json();

        displayTransactions(transactions);

    } catch (error) {

        console.error(error);

        alert("Unable to filter transactions");
    }
}


loadTransactions();