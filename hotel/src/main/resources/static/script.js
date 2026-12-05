
const API_URL = "http://localhost:8080/api/bookings";

let bookings = [];

// Get HTML elements
const bookingForm = document.getElementById("bookingForm");
const bookingTable = document.getElementById("bookingTable");
const message = document.getElementById("message");

// Display messages
function showMessage(text, type = "success") {
    message.textContent = text;
    message.className = type;

    setTimeout(() => {
        message.textContent = "";
        message.className = "";
    }, 3000);
}

// API error handling
async function handleResponse(response) {
    if (!response.ok) {
        const errorText = await response.text();
        throw new Error(errorText || `Request failed: ${response.status}`);
    }

    if (response.status === 204) {
        return null;
    }

    return response.json();
}

// Load all bookings
async function loadBookings() {
    try {
        const response = await fetch(API_URL);
        bookings = await handleResponse(response);

        updateDashboard();
        displayBookings(bookings);

    } catch (error) {
        showMessage("Unable to load bookings. Check your backend.", "error");
        console.error(error);
    }
}

// Update dashboard counts
function updateDashboard() {
    document.getElementById("totalBookings").textContent =
        bookings.length;

    document.getElementById("confirmedBookings").textContent =
        bookings.filter(b => b.bookingStatus === "CONFIRMED").length;

    document.getElementById("pendingBookings").textContent =
        bookings.filter(b => b.bookingStatus === "PENDING").length;

    document.getElementById("cancelledBookings").textContent =
        bookings.filter(b => b.bookingStatus === "CANCELLED").length;
}

// Display booking records
function displayBookings(data) {
    bookingTable.innerHTML = "";

    if (!data || data.length === 0) {
        const row = document.createElement("tr");
        const cell = document.createElement("td");

        cell.colSpan = 10;
        cell.textContent = "No bookings found.";

        row.appendChild(cell);
        bookingTable.appendChild(row);
        return;
    }

    data.forEach(booking => {
        const row = document.createElement("tr");

        const values = [
            booking.id,
            booking.customerName,
            booking.phoneNumber,
            booking.roomNumber,
            booking.roomType,
            booking.checkinDate,
            booking.checkoutDate,
            booking.numberOfGuests,
            booking.bookingStatus
        ];

        values.forEach((value, index) => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";

            if (index === 8) {
                cell.classList.add(
                    "status",
                    String(value || "").toLowerCase()
                );
            }

            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.type = "button";
        editButton.dataset.action = "edit";
        editButton.dataset.id = booking.id;

        const cancelButton = document.createElement("button");
        cancelButton.textContent = "Cancel";
        cancelButton.type = "button";
        cancelButton.dataset.action = "cancel";
        cancelButton.dataset.id = booking.id;
        cancelButton.disabled = booking.bookingStatus === "CANCELLED";

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.type = "button";
        deleteButton.dataset.action = "delete";
        deleteButton.dataset.id = booking.id;

        actionCell.append(editButton, cancelButton, deleteButton);
        row.appendChild(actionCell);

        bookingTable.appendChild(row);
    });
}

// Add or update booking
bookingForm.addEventListener("submit", async function(event) {
    event.preventDefault();

    const id = document.getElementById("bookingId").value;

    const booking = {
        customerName: document.getElementById("customerName").value.trim(),
        phoneNumber: document.getElementById("phoneNumber").value.trim(),
        roomNumber: document.getElementById("roomNumber").value.trim(),
        roomType: document.getElementById("roomType").value,
        checkinDate: document.getElementById("checkinDate").value,
        checkoutDate: document.getElementById("checkoutDate").value,
        numberOfGuests: Number(document.getElementById("numberOfGuests").value),
        bookingStatus: document.getElementById("bookingStatus").value
    };

    // Validate dates
    if (booking.checkoutDate <= booking.checkinDate) {
        showMessage("Check-out date must be after check-in date.", "error");
        return;
    }

    if (booking.numberOfGuests < 1) {
        showMessage("Number of guests must be at least 1.", "error");
        return;
    }

    if (!/^[0-9]{7,15}$/.test(booking.phoneNumber)) {
        showMessage("Enter a valid phone number.", "error");
        return;
    }

    try {
        const url = id ? `${API_URL}/${id}` : API_URL;
        const method = id ? "PUT" : "POST";

        const response = await fetch(url, {
            method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(booking)
        });

        await handleResponse(response);

        showMessage(
            id ? "Booking updated successfully!" : "Booking added successfully!"
        );

        resetForm();
        await loadBookings();

    } catch (error) {
        showMessage(error.message || "Unable to save booking.", "error");
        console.error(error);
    }
});

// Edit booking
function editBooking(id) {
    const booking = bookings.find(b => b.id === Number(id));

    if (!booking) {
        showMessage("Booking not found.", "error");
        return;
    }

    document.getElementById("bookingId").value = booking.id;
    document.getElementById("customerName").value = booking.customerName;
    document.getElementById("phoneNumber").value = booking.phoneNumber;
    document.getElementById("roomNumber").value = booking.roomNumber;
    document.getElementById("roomType").value = booking.roomType;
    document.getElementById("checkinDate").value = booking.checkinDate;
    document.getElementById("checkoutDate").value = booking.checkoutDate;
    document.getElementById("numberOfGuests").value = booking.numberOfGuests;
    document.getElementById("bookingStatus").value = booking.bookingStatus;

    document.getElementById("formTitle").textContent = "Update Booking";
    document.getElementById("submitBtn").textContent = "Update Booking";

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}

// Cancel booking
async function cancelBooking(id) {
    if (!confirm("Are you sure you want to cancel this booking?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}/cancel`, {
            method: "PUT"
        });

        await handleResponse(response);

        showMessage("Booking cancelled successfully!");
        await loadBookings();

    } catch (error) {
        showMessage("Unable to cancel booking.", "error");
        console.error(error);
    }
}

// Delete booking
async function deleteBooking(id) {
    if (!confirm("Are you sure you want to delete this booking?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        await handleResponse(response);

        showMessage("Booking deleted successfully!");
        await loadBookings();

    } catch (error) {
        showMessage("Unable to delete booking.", "error");
        console.error(error);
    }
}

// Handle table action buttons
bookingTable.addEventListener("click", function(event) {
    const button = event.target.closest("button[data-action]");

    if (!button) return;

    const id = button.dataset.id;
    const action = button.dataset.action;

    if (action === "edit") {
        editBooking(id);
    } else if (action === "cancel") {
        cancelBooking(id);
    } else if (action === "delete") {
        deleteBooking(id);
    }
});

// Search bookings
async function searchBookings() {
    const searchType = document.getElementById("searchType").value;
    const searchValue = document.getElementById("searchValue").value.trim();

    if (!searchValue) {
        showMessage("Please enter a search value.", "error");
        return;
    }

    const encodedValue = encodeURIComponent(searchValue);

    let searchURL = "";

    if (searchType === "customer") {
        searchURL = `${API_URL}/customer/${encodedValue}`;
    } else if (searchType === "room") {
        searchURL = `${API_URL}/room/${encodedValue}`;
    } else if (searchType === "status") {
        searchURL = `${API_URL}/status/${encodedValue}`;
    }

    try {
        const response = await fetch(searchURL);
        const result = await handleResponse(response);

        displayBookings(result);

        if (result.length === 0) {
            showMessage("No matching bookings found.", "error");
        }

    } catch (error) {
        showMessage("Search failed. Please try again.", "error");
        console.error(error);
    }
}

// Clear booking form
function resetForm() {
    bookingForm.reset();

    document.getElementById("bookingId").value = "";
    document.getElementById("formTitle").textContent = "Add New Booking";
    document.getElementById("submitBtn").textContent = "Add Booking";
}

// Load bookings when page opens
document.addEventListener("DOMContentLoaded", loadBookings);

// Make functions available to HTML onclick attributes
window.loadBookings = loadBookings;
window.searchBookings = searchBookings;
window.resetForm = resetForm;
