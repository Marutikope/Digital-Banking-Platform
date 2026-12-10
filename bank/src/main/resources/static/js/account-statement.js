const fromDate = document.getElementById("fromDate");
const toDate = document.getElementById("toDate");
const viewStatementBtn = document.getElementById("viewStatementBtn");
const statementTableBody = document.getElementById("statementTableBody");
const message = document.getElementById("message");

viewStatementBtn.addEventListener("click", async function () {

    const from = fromDate.value;
    const to = toDate.value;

    if (!from || !to) {
        message.textContent = "Please select both From Date and To Date.";
        return;
    }

    if (from > to) {
        message.textContent = "From Date cannot be after To Date.";
        return;
    }


    const token = localStorage.getItem("jwtToken");

    if (!token) {
        message.textContent = "Please login first.";
        return;
    }

    try {

        const response = await fetch(
            `/api/transactions/statement?fromDate=${from}&toDate=${to}`,
            {
                method: "GET",
                headers: {
                    "Authorization": `Bearer ${token}`
                }
            }
        );

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(
                errorText || "Failed to fetch account statement"
            );
        }

        const statement = await response.json();


        statementTableBody.innerHTML = "";

        statement.forEach(transaction => {

            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${transaction.date}</td>
                <td>${transaction.transactionType}</td>
                <td>${transaction.debit}</td>
                <td>${transaction.credit}</td>
                <td>${transaction.balance}</td>
                <td>${transaction.reference}</td>
            `;

            statementTableBody.appendChild(row);
        });

        message.textContent =
            "Account statement loaded successfully.";

    } catch (error) {

        statementTableBody.innerHTML = "";

        message.textContent = error.message;
    }
});