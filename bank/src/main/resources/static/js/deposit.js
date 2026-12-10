// const depositForm = document.getElementById("depositForm");

// depositForm.addEventListener("submit", async function(event){

//     event.preventDefault();

//     const accountNumber = document.getElementById("accountNumber").value;
//     const amount = document.getElementById("amount").value;

//     console.log("Account Number:",accountNumber);
//     console.log("Amount:",amount);

//     const token = localStorage.getItem("jwtToken");

//     console.log("Account Number:",accountNumber);
//     console.log("Amount:",amount);
//     console.log("JWT Token:",token);

//     const url = `http://localhost:8088/api/transactions/deposit?accountNumber=${accountNumber}&amount=${amount}`;

//     try{
//         const response = await fetch(url,{
//             method:"POST",
//             headers:{
//                 "Authorization":`Bearer ${token}`
//             }
//         });

//         const message = document.getElementById("message");

//         if(response.ok){
//             const result = await response.text();
//             message.textContent = result;
//         }else{
//             const error = await response.text();
//             message.textContent = "Deposit failed:" + error;
//         }

//     }catch(error){

//             console.error("Error:", error);
//              document.getElementById("message").textContent = error.message;
//     }

// });


const depositForm = document.getElementById("depositForm");

depositForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const accountNumber = document.getElementById("accountNumber").value;
    const amount = document.getElementById("amount").value;

    console.log("Account Number:", accountNumber);
    console.log("Amount:", amount);

    const token = localStorage.getItem("jwtToken");

    console.log("JWT Token:", token);

    const url = `http://localhost:8089/api/transactions/deposit?accountNumber=${accountNumber}&amount=${amount}`;

    try {

        const response = await fetch(url, {
            method: "POST",
            headers: {
                "Authorization": `Bearer ${token}`
            }
        });

        const message = document.getElementById("message");

        if (response.ok) {

            const result = await response.text();
            message.textContent = result;

        } else {

            const error = await response.text();
            message.textContent = "Deposit failed: " + error;

        }

    } catch (error) {

        console.error("Error:", error);
        document.getElementById("message").textContent = error.message;

    }

});