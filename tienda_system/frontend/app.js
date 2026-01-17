async function load() {
  const res = await fetch("http://localhost:8000");
  const data = await res.json();
  document.getElementById("list").innerHTML =
    "<li>" + data.msg + "</li>";
}
