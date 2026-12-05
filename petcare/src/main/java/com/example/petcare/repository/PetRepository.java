package com.example.petcare.repository;

import com.example.petcare.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PetRepository
        extends JpaRepository<Pet, Long> {

    boolean existsByPetNameAndOwnerPhone(
        String petName, String ownerPhone
    );
}