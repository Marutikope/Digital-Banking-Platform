const registrationForm = document.getElementById("registrationForm");

registrationForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const firstName = document.getElementById("firstName").value;
    const lastName = document.getElementById("lastName").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const phone = document.getElementById("phone").value;

    const customer = {
        firstName: firstName,
        lastName: lastName,
        email: email,
        password: password,
        phone: phone
    };

    try {

        const response = await fetch("/api/customers/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(customer)
        });

        if (response.ok) {
            alert("Customer registered successfully!");
            registrationForm.reset();
        }else {
        alert("Registration failed. Server status: " + response.status);
      }

    } catch (error) {
        alert("Something went wrong!");
        console.error(error);
    }

});