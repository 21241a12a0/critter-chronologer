package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PetService {
    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;

    public PetService(PetRepository petRepository, CustomerRepository customerRepository) {
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }

    public Pet save(Pet pet, long ownerId) {
        Customer owner = customerRepository.findById(ownerId)
                .orElseThrow(() -> new IllegalArgumentException("Owner not found: " + ownerId));
        pet.setOwner(owner);
        Pet saved = petRepository.save(pet);
        if (!owner.getPets().contains(saved)) {
            owner.getPets().add(saved);
        }
        return saved;
    }

    public Pet findById(long id) { return petRepository.findById(id).orElse(null); }
    public List<Pet> findAll() { return petRepository.findAll(); }
    public List<Pet> findAllByOwnerId(long ownerId) { return petRepository.findAllByOwnerId(ownerId); }
}
