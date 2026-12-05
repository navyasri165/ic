package com.example.petcare.controller;

import com.example.petcare.entity.Pet;
import com.example.petcare.service.PetService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin(origins = "*")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    // 1. POST - Create Pet
    @PostMapping
    public ResponseEntity<Pet> createPet(@RequestBody Pet pet) {

        Pet savedPet = petService.createPet(pet);

        return new ResponseEntity<>(
            savedPet, HttpStatus.CREATED
        );
    }

    // 2. GET - Get All Pets
    @GetMapping
    public ResponseEntity<List<Pet>> getAllPets() {

        List<Pet> pets = petService.getAllPets();

        return ResponseEntity.ok(pets);
    }

    // 3. GET - Get Pet By ID
    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPetById(
            @PathVariable Long id) {

        Pet pet = petService.getPetById(id);

        return ResponseEntity.ok(pet);
    }

    // 4. PUT - Update Pet
    @PutMapping("/{id}")
    public ResponseEntity<Pet> updatePet(
            @PathVariable Long id,
            @RequestBody Pet pet) {

        Pet updatedPet = petService.updatePet(id, pet);

        return ResponseEntity.ok(updatedPet);
    }

    // 5. DELETE - Delete Pet
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePet(
            @PathVariable Long id) {

        petService.deletePet(id);

        return ResponseEntity.ok(
            "Pet deleted successfully"
        );
    }
}