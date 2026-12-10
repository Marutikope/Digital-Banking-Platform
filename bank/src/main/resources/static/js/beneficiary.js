document.getElementById("beneficiaryForm")
    .addEventListener("submit", async function(event) {

        event.preventDefault();

        const token = localStorage.getItem("jwtToken");

        if (!token) {
            document.getElementById("message").innerText =
                "Please login first.";
            return;
        }

        const name = document.getElementById("name").value;
        const accountNumber =
            document.getElementById("accountNumber").value;
        const bankName =
            document.getElementById("bankName").value;
        const ifscCode =
            document.getElementById("ifscCode").value;

        const beneficiary = {
            name: name,
            accountNumber: accountNumber,
            bankName: bankName,
            ifscCode: ifscCode
        };

        try {

            const response = await fetch("/api/beneficiaries", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": "Bearer " + token
                },
                body: JSON.stringify(beneficiary)
            });

            if (!response.ok) {
                throw new Error("Failed to add beneficiary");
            }

            const savedBeneficiary = await response.json();

            document.getElementById("message").innerText =
                "Beneficiary added successfully.";

            document.getElementById("beneficiaryForm").reset();

            console.log(savedBeneficiary);

            loadBeneficiaries();

        } catch (error) {

            console.error(error);

            document.getElementById("message").innerText =
                "Unable to add beneficiary.";
        }
    });


async function loadBeneficiaries() {

    const token = localStorage.getItem("jwtToken");

    if (!token) {
        document.getElementById("message").innerText =
            "Please login first.";
        return;
    }

    try {

        const response = await fetch("/api/beneficiaries", {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!response.ok) {
            throw new Error("Failed to load beneficiaries");
        }

        const beneficiaries = await response.json();

        console.log(beneficiaries);

        const tableBody =
            document.getElementById("beneficiaryTableBody");

        tableBody.innerHTML = "";

        beneficiaries.forEach(beneficiary => {

            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${beneficiary.id}</td>
                <td>${beneficiary.name}</td>
                <td>${beneficiary.accountNumber}</td>
                <td>${beneficiary.bankName}</td>
                <td>${beneficiary.ifscCode}</td> 
                 <td>
                <button onclick="deleteBeneficiary(${beneficiary.id})">
                Delete
            </button>
        </td>
            `;

            tableBody.appendChild(row);
        });

    } catch (error) {

        console.error(error);

        document.getElementById("message").innerText =
            "Unable to load beneficiaries.";
    }
}

   async function deleteBeneficiary(id) {

    const token = localStorage.getItem("jwtToken");

    if(!token){
        alert("Please login first");
        return;
    }

    try{
        const response = await fetch("/api/beneficiaries/" + id,{
            method:"DELETE",

            headers:{
                "Authorization":"Bearer " + token
            }
        });

        if(!response.ok){
            throw new Error("Failed to delete beneficiary");
        }

        alert("Beneficiary deleted suessfully.");
    }catch(error){

        console.error(error);

        alert("Unable to delete beneficiary.");
        loadBeneficiaries();
    }
    
   
}