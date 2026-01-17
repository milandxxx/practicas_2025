async function login() {
  const res = await fetch("http://localhost:8000/login", {
    method: "POST",
    headers: {"Content-Type": "application/json"},
    body: JSON.stringify({
      username: document.getElementById("user").value,
      password: document.getElementById("pass").value
    })
  });

  const data = await res.json();

  if (data.error) {
    document.getElementById("msg").innerText = data.error;
    return;
  }

  localStorage.setItem("token", data.token);
  localStorage.setItem("role", data.role);

  if (data.role === "admin") {
    window.location.href = "admin.html";
  } else {
    window.location.href = "ventas.html";
  }
}
