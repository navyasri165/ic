const API_URL = "http://localhost:8081/api/pets";

// Load all pets when page opens
document.addEventListener("DOMContentLoaded", getAllPets);


// 1. GET ALL PETS
async function getAllPets() {

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch pets");
        }

        const pets = await response.json();

        displayPets(pets);

    } catch (error) {
        alert(error.message);
    }
}


// Display pets in table
function displayPets(pets) {

    const tableBody = document.getElementById("petTableBody");

    tableBody.innerHTML = "";

    pets.forEach(pet => {

        const row = document.createElement("tr");

        const values = [
            pet.petId,
            pet.petName,
            pet.petType,
            pet.breed,
            pet.age,
            pet.ownerName,
            pet.ownerPhone,
            pet.registrationDate
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.className = "edit-btn";
        editButton.addEventListener("click", () => editPet(pet.petId));

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-btn";
        deleteButton.addEventListener("click", () => deletePet(pet.petId));

        actionCell.append(editButton, deleteButton);
        row.appendChild(actionCell);

        tableBody.appendChild(row);
    });
}


// 2. POST - ADD PET
document.getElementById("petForm").addEventListener("submit",
    async function(event) {

        event.preventDefault();

        const petId = document.getElementById("petId").value;

        const pet = {
            petName: document.getElementById("petName").value,
            petType: document.getElementById("petType").value,
            breed: document.getElementById("breed").value,
            age: Number(document.getElementById("age").value),
            ownerName: document.getElementById("ownerName").value,
            ownerPhone: document.getElementById("ownerPhone").value,
            registrationDate: document.getElementById("registrationDate").value
        };

        try {

            let response;

            if (petId) {

                // 3. PUT - UPDATE PET
                response = await fetch(`${API_URL}/${petId}`, {
                    method: "PUT",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(pet)
                });

            } else {

                // POST - CREATE PET
                response = await fetch(API_URL, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(pet)
                });
            }

            if (!response.ok) {
                const error = await response.json();
                throw new Error(error.error || "Operation failed");
            }

            alert(petId ?
                "Pet updated successfully!" :
                "Pet added successfully!");

            resetForm();
            getAllPets();

        } catch (error) {
            alert(error.message);
        }
    }
);


// 4. GET PET BY ID
async function searchPet() {

    const id = document.getElementById("searchId").value;
    const result = document.getElementById("searchResult");

    if (!id || Number(id) <= 0) {
        alert("Please enter a valid Pet ID");
        return;
    }

    try {

        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Pet not found!");
        }

        const pet = await response.json();

        result.textContent =
            `ID: ${pet.petId} | Name: ${pet.petName} | Type: ${pet.petType} | Owner: ${pet.ownerName}`;

    } catch (error) {

        result.textContent = error.message;
    }
}


// 5. EDIT PET
async function editPet(id) {

    try {

        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Pet not found");
        }

        const pet = await response.json();

        document.getElementById("petId").value = pet.petId;
        document.getElementById("petName").value = pet.petName;
        document.getElementById("petType").value = pet.petType;
        document.getElementById("breed").value = pet.breed;
        document.getElementById("age").value = pet.age;
        document.getElementById("ownerName").value = pet.ownerName;
        document.getElementById("ownerPhone").value = pet.ownerPhone;
        document.getElementById("registrationDate").value =
            pet.registrationDate;

        document.getElementById("formTitle").textContent = "Update Pet";

        document.getElementById("submitBtn").textContent = "Update Pet";

        window.scrollTo({
            top: 0,
            behavior: "smooth"
        });

    } catch (error) {
        alert(error.message);
    }
}


// 6. DELETE PET
async function deletePet(id) {

    if (!confirm("Are you sure you want to delete this pet?")) {
        return;
    }

    try {

        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete pet");
        }

        alert("Pet deleted successfully!");

        getAllPets();

    } catch (error) {
        alert(error.message);
    }
}


// Clear form
function resetForm() {

    document.getElementById("petForm").reset();

    document.getElementById("petId").value = "";

    document.getElementById("formTitle").textContent =
        "Register New Pet";

    document.getElementById("submitBtn").textContent = "Add Pet";
}