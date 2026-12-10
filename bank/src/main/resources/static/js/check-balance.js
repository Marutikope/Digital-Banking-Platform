function loadBalance(){

    const token = localStorage.getItem("jwtToken");

    if(!token){
        document.getElementById("message").innerText = "Please login first.";
        return;
    }

    fetch("/api/accounts/balance",{
        method:"GET",
        headers:{
            "Authorization":"Bearer " + token
        }
    })

    .then(response =>{
        if(!response.ok){
            throw new Error("failed to load balance");
        }
        return response.json();
    })
    .then(balance =>{
        document.getElementById("balance").innerText = 
         "Balance: ₹" + balance;
    })
    .catch(error =>{
        console.error(error);
        document.getElementById("message").innerText = 
         "Unable to load balance.";
    })
}
loadBalance();