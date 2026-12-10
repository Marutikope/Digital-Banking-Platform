function openCustomers() {

    window.location.href = "admin-customer.html";

}

function openAccounts() {

    window.location.href = "admin-account.html";

}

function openTransactions() {

    window.location.href = "admin-transaction.html";

}

function logout() {

    localStorage.removeItem("jwtToken");

    window.location.href = "login.html";

}