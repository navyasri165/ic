package com.example.petcare.dao;

import com.example.petcare.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PetDao extends JpaRepository<Pet, Long> {

    // Check duplicate pet records
    boolean existsByPetNameAndOwnerPhone(
        String petName,
        String ownerPhone
    );

}