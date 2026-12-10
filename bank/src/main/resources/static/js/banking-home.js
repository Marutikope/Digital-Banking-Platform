const token = localStorage.getItem("jwtToken");

if(!token){
    window.location.href = "login.html";
}

const logoutButton = document.getElementById("logoutButton");

logoutButton.addEventListener("click", function() {
    localStorage.removeItem("jwtToken");
    window.location.href = "login.html";
});