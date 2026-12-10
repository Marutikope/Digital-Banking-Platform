const withdrawForm = document.getElementById("withdrawForm");

withdrawForm.addEventListener("submit",async function(event){

    event.preventDefault();

    const accountNumber = document.getElementById("accountNumber").value;
    const amount = document.getElementById("amount").value;
    const token = localStorage.getItem("jwtToken");

    console.log("Account Number:",accountNumber);
    console.log("Amount:",amount);
    console.log("JWT Token:",token);

    try{
    const response = await fetch(
        `http://localhost:8089/api/transactions/withdraw?accountNumber=${accountNumber}&amount=${amount}`,
        {
            method:"POST",
            headers:{
                "Authorization":`Bearer ${token}`
            }
        }
    );

    const message = document.getElementById("message");

    if(response.ok){
        const result = await response.text();
        message.textContent = result;
    }else{
        const error = await response.text();
        message.textContent = "Withdrawl failed: " + error;

    } 
}catch(error){

    console.error("Error:",error);
    document.getElementById("message").textContent = error.message;
}
    

});
