const API = "/api/v1/theatre-bookings";
const $ = id => document.getElementById(id);

function showMessage(message, type = "success") {
  const box = $("message"); box.textContent = message;
  box.className = `alert alert-${type}`;
}
function clearMessage() { $("message").className = "alert d-none"; }
function formData() {
  const seats = Number($("seatsBooked").value);
  const price = Number($("unitPrice").value);
  return {
    customerName: $("customerName").value.trim(), movieName: $("movieName").value.trim(),
    showDate: $("showDate").value, showTime: $("showTime").value.trim().toUpperCase(),
    seatsBooked: seats, unitPrice: price
  };
}
function updateTotal() {
  const seats = Number($("seatsBooked").value || 0), price = Number($("unitPrice").value || 0);
  $("totalAmount").value = seats > 0 && price > 0 ? (seats * price).toFixed(2) : "";
}
async function request(url, options = {}) {
  const response = await fetch(url, { headers: { "Content-Type": "application/json", ...(options.headers || {}) }, ...options });
  if (!response.ok) {
    let message = `Request failed (${response.status})`;
    try { const data = await response.json(); message = Object.values(data).join("; ") || message; } catch (_) {}
    throw new Error(message);
  }
  if (response.status === 204) return null;
  return response.json();
}
async function loadBookings(url = API) {
  try {
    const bookings = await request(url);
    const rows = $("bookingRows"); rows.innerHTML = "";
    if (!bookings.length) { rows.innerHTML = '<tr><td colspan="9" class="text-center text-muted">No bookings found</td></tr>'; return; }
    bookings.forEach(b => {
      const tr = document.createElement("tr");
      [b.bookingId, b.customerName, b.movieName, b.showDate, b.showTime, b.seatsBooked,
       `₹${Number(b.unitPrice).toFixed(2)}`, `₹${Number(b.totalAmount).toFixed(2)}`].forEach(value => {
        const td = document.createElement("td"); td.textContent = value ?? ""; tr.appendChild(td);
      });
      const actions = document.createElement("td");
      const edit = document.createElement("button"); edit.className = "btn btn-sm btn-warning me-1"; edit.textContent = "Edit"; edit.onclick = () => editBooking(b);
      const del = document.createElement("button"); del.className = "btn btn-sm btn-danger"; del.textContent = "Cancel"; del.onclick = () => cancelBooking(b.bookingId);
      actions.append(edit, del); tr.appendChild(actions); rows.appendChild(tr);
    });
  } catch (error) { showMessage(error.message, "danger"); }
}
function editBooking(b) {
  $("bookingId").value = b.bookingId; $("customerName").value = b.customerName;
  $("movieName").value = b.movieName; $("showDate").value = b.showDate;
  $("showTime").value = b.showTime; $("seatsBooked").value = b.seatsBooked;
  $("unitPrice").value = b.unitPrice; updateTotal();
  $("formTitle").textContent = "Update Booking"; $("saveBtn").textContent = "Update Booking";
  window.scrollTo({ top: 0, behavior: "smooth" }); clearMessage();
}
function resetForm() {
  $("bookingForm").reset(); $("bookingId").value = ""; $("totalAmount").value = "";
  $("formTitle").textContent = "Add New Booking"; $("saveBtn").textContent = "Save Booking";
}
async function cancelBooking(id) {
  if (!confirm(`Cancel booking ${id}?`)) return;
  try { await request(`${API}/${id}`, { method: "DELETE" }); showMessage("Booking cancelled successfully."); loadBookings(); }
  catch (error) { showMessage(error.message, "danger"); }
}
$("bookingForm").addEventListener("submit", async event => {
  event.preventDefault(); clearMessage();
  const id = $("bookingId").value;
  try {
    await request(id ? `${API}/${id}` : API, { method: id ? "PUT" : "POST", body: JSON.stringify(formData()) });
    showMessage(id ? "Booking updated successfully." : "Booking added successfully.");
    resetForm(); loadBookings();
  } catch (error) { showMessage(error.message, "danger"); }
});
$("seatsBooked").addEventListener("input", updateTotal);
$("unitPrice").addEventListener("input", updateTotal);
$("resetBtn").addEventListener("click", resetForm);
$("showAll").addEventListener("click", () => loadBookings());
$("dateReport").addEventListener("click", () => {
  const date = $("reportDate").value; if (!date) return showMessage("Select a show date.", "warning");
  loadBookings(`${API}/reports/date?${new URLSearchParams({ showDate: date })}`);
});
$("movieReport").addEventListener("click", () => {
  const movieName = $("reportMovie").value.trim(); if (!movieName) return showMessage("Enter a movie name.", "warning");
  loadBookings(`${API}/reports/movie?${new URLSearchParams({ movieName })}`);
});
$("customerReport").addEventListener("click", () => {
  const customerName = $("reportCustomer").value.trim(); if (!customerName) return showMessage("Enter a customer name.", "warning");
  loadBookings(`${API}/reports/customer?${new URLSearchParams({ customerName })}`);
});
document.addEventListener("DOMContentLoaded", () => loadBookings());
