const API_URL = "http://localhost:8089/api/admin/accounts";

async function loadAccounts() {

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
            throw new Error("Failed to load accounts");
        }

        const accounts = await response.json();

        displayAccounts(accounts);

    } catch (error) {

        console.error(error);
        alert("Unable to load accounts");

    }
}


function displayAccounts(accounts) {

    const tableBody = document.getElementById("accountTableBody");

    tableBody.innerHTML = "";

    accounts.forEach(account => {

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${account.id}</td>

            <td>${account.accountNumber}</td>

            <td>${account.accountType}</td>

            <td>${account.bankName}</td>

            <td>${account.balance}</td>

            <td>${account.status}</td>

            <td>
                ${account.customer
                    ? account.customer.firstName + " " + account.customer.lastName
                    : "N/A"
                }
            </td>

            <td>${account.createdAt}</td>

            <td>

                <button onclick="viewAccount(${account.id})">
                    View
                </button>

                ${
                    account.status === "ACTIVE"
                    ?
                    `<button onclick="blockAccount(${account.id})">
                        Block
                    </button>`
                    :
                    `<button onclick="activateAccount(${account.id})">
                        Activate
                    </button>`
                }

            </td>
        `;

        tableBody.appendChild(row);

    });
}


async function viewAccount(id) {

    const token = localStorage.getItem("jwtToken");

    const response = await fetch(`${API_URL}/${id}`, {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token,
            "Content-Type": "application/json"
        }
    });

    if (!response.ok) {
        alert("Account not found");
        return;
    }

    const account = await response.json();

    alert(
        "ID: " + account.id +
        "\nAccount Number: " + account.accountNumber +
        "\nAccount Type: " + account.accountType +
        "\nBank Name: " + account.bankName +
        "\nBalance: " + account.balance +
        "\nStatus: " + account.status
    );
}


async function blockAccount(id) {

    const token = localStorage.getItem("jwtToken");

    const response = await fetch(`${API_URL}/${id}/block`, {
        method: "PUT",
        headers: {
            "Authorization": "Bearer " + token,
            "Content-Type": "application/json"
        }
    });

    if (response.status === 403) {
        alert("Access denied. Admin only.");
        return;
    }

    if (response.ok) {

        alert("Account blocked successfully");

        loadAccounts();

    } else {

        alert("Failed to block account");

    }
}


async function activateAccount(id) {

    const token = localStorage.getItem("jwtToken");

    const response = await fetch(`${API_URL}/${id}/active`, {
        method: "PUT",
        headers: {
            "Authorization": "Bearer " + token,
            "Content-Type": "application/json"
        }
    });

    if (response.status === 403) {
        alert("Access denied. Admin only.");
        return;
    }

    if (response.ok) {

        alert("Account activated successfully");

        loadAccounts();

    } else {

        alert("Failed to activate account");

    }
}


loadAccounts();