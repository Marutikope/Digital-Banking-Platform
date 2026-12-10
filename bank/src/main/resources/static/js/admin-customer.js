const API_URL = "http://localhost:8089/api/admin/customers"

async function loadCustomers() {

    try {

        const token = localStorage.getItem("jwtToken");
        console.log("JWT token:",token);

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
            throw new Error("Failed to load customers");
        }

        const customers = await response.json();

        displayCustomers(customers);

    } catch (error) {

        console.error(error);
        alert("Unable to load customers");

    }
}

function displayCustomers(customers) {

    const tableBody = document.getElementById("customerTableBody");

    tableBody.innerHTML = "";

    customers.forEach(customer => {

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${customer.id}</td>
            <td>${customer.firstName}</td>
            <td>${customer.lastName}</td>
            <td>${customer.email}</td>
            <td>${customer.phone}</td>
            <td>${customer.active ? "ACTIVE" : "BLOCKED"}</td>

            <td>

                <button onclick="viewCustomer(${customer.id})">
                    View
                </button>

                ${
                    customer.active
                    ?
                    `<button onclick="blockCustomer(${customer.id})">
                        Block
                    </button>`
                    :
                    `<button onclick="unblockCustomer(${customer.id})">
                        Unblock
                    </button>`
                }

            </td>
        `;

        tableBody.appendChild(row);

    });
}

async function viewCustomer(id) {

    const token = localStorage.getItem("jwtToken");

    const response = await fetch(`${API_URL}/${id}`, {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token,
            "Content-Type": "application/json"
        }
    });

    if (!response.ok) {
        alert("Customer not found");
        return;
    }

    const customer = await response.json();

    alert(
        "ID: " + customer.id +
        "\nName: " + customer.firstName + " " + customer.lastName +
        "\nEmail: " + customer.email +
        "\nPhone: " + customer.phone +
        "\nStatus: " + (customer.active ? "ACTIVE" : "BLOCKED")
    );
}

async function blockCustomer(id) {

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
        alert("Customer blocked successfully");
        loadCustomers();
    } else {
        alert("Failed to block customer");
    }
}

async function unblockCustomer(id) {

    const token = localStorage.getItem("jwtToken");

    const response = await fetch(`${API_URL}/${id}/unblock`, {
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
        alert("Customer unblocked successfully");
        loadCustomers();
    } else {
        alert("Failed to unblock customer");
    }
}


loadCustomers();