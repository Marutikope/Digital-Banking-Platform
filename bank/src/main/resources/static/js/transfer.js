const transferForm = document.getElementById("transferForm");

const beneficiarySelect = document.getElementById("beneficiary");
const token = localStorage.getItem("jwtToken");

async function loadBeneficiaries() {

    try {

        const response = await fetch(
            "http://localhost:8089/api/beneficiaries",
            {
                method: "GET",
                headers: {
                    "Authorization": `Bearer ${token}`
                }
            }
        );

        const beneficiaries = await response.json();

        beneficiaries.forEach(function(beneficiary) {

            const option = document.createElement("option");

            option.value = beneficiary.id;
            option.textContent = beneficiary.name;

            beneficiarySelect.appendChild(option);
        });

        console.log("Beneficiaries:", beneficiaries);

    } catch (error) {

        console.error("Error loading beneficiaries:", error);
    }
}
  
loadBeneficiaries();

transferForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const fromAccountNumber =
        document.getElementById("fromAccountNumber").value;

    const beneficiaryId =
        Number(document.getElementById("beneficiary").value);

    const amount =
        Number(document.getElementById("amount").value);

    console.log("From Account:", fromAccountNumber);
    console.log("Beneficiary ID:", beneficiaryId);
    console.log("Amount:", amount);
    console.log("JWT Token:", token);

    try {

        const response = await fetch(
            "http://localhost:8089/api/transactions/transfer",
            {
                method: "POST",

                headers: {
                    "Content-Type": "application/json",
                    "Authorization": `Bearer ${token}`
                },

                body: JSON.stringify({
                    fromAccountNumber: fromAccountNumber,
                    beneficiaryId: beneficiaryId,
                    amount: amount
                })
            }
        );

        const message =
            document.getElementById("message");

        if (response.ok) {

            const result =
                await response.text();

            message.textContent = result;

        } else {

            const error =
                await response.text();

            message.textContent =
                "Transfer failed: " + error;
        }

    } catch (error) {

        console.error("Error:", error);

        document.getElementById("message").textContent =
            error.message;
    }

});