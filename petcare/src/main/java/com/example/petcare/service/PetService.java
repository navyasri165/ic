package com.example.petcare.service;

import com.example.petcare.entity.Pet;
import com.example.petcare.repository.PetRepository;

import org.springframework.stereotype.Service;
import java.util.List;

public interface PetService {

    Pet createPet(Pet pet);

    List<Pet> getAllPets();

    Pet getPetById(Long id);

    Pet updatePet(Long id, Pet pet);

    void deletePet(Long id);
}

@Service
class PetServiceImpl implements PetService {

    private final PetRepository petRepository;

    public PetServiceImpl(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    // Create Pet
    @Override
    public Pet createPet(Pet pet) {

        boolean exists =
            petRepository.existsByPetNameAndOwnerPhone(
                pet.getPetName(),
                pet.getOwnerPhone()
            );

        if (exists) {
            throw new RuntimeException(
                "Pet record already exists"
            );
        }

        pet.setPetId(null);

        return petRepository.save(pet);
    }

    // Get All Pets
    @Override
    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    // Get Pet By ID
    @Override
    public Pet getPetById(Long id) {

        return petRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException(
                    "Pet not found with ID: " + id
                )
            );
    }

    // Update Pet
    @Override
    public Pet updatePet(Long id, Pet pet) {

        Pet existingPet = getPetById(id);

        existingPet.setPetName(pet.getPetName());
        existingPet.setPetType(pet.getPetType());
        existingPet.setBreed(pet.getBreed());
        existingPet.setAge(pet.getAge());
        existingPet.setOwnerName(pet.getOwnerName());
        existingPet.setOwnerPhone(pet.getOwnerPhone());
        existingPet.setRegistrationDate(
            pet.getRegistrationDate()
        );

        return petRepository.save(existingPet);
    }

    // Delete Pet
    @Override
    public void deletePet(Long id) {

        Pet existingPet = getPetById(id);

        petRepository.delete(existingPet);
    }
}