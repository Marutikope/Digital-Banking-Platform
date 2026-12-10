const accoundata = JSON.parse(localStorage.getItem("account"));

if(accoundata){

    document.getElementById("accountNumber").textContent = 
    accoundata.accountNumber;

    document.getElementById("accountType").textContent = 
    accoundata.accountType;

    document.getElementById("bankName").textContent = 
    accoundata.bankName;

    document.getElementById("balance").textContent = 
    accoundata.balance;

    document.getElementById("status").textContent = 
    accoundata.status;

    document.getElementById("createdAt").textContent = 
    accoundata.createdAt;

    document.getElementById("customerId").textContent = 
    accoundata.customer.id;

    document.getElementById("firstName").textContent = 
    accoundata.customer.firstName;

    document.getElementById("lastName").textContent = 
    accoundata.customer.lastName;

    document.getElementById("email").textContent = 
    accoundata.customer.email;

    document.getElementById("phone").textContent = 
    accoundata.customer.phone;

}