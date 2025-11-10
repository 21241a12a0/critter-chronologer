package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final PetRepository petRepository;

    public CustomerService(CustomerRepository customerRepository, PetRepository petRepository) {
        this.customerRepository = customerRepository;
        this.petRepository = petRepository;
    }

    public Customer save(Customer customer, List<Long> petIds) {
        Customer saved = customerRepository.save(customer);
        if (petIds != null && !petIds.isEmpty()) {
            List<Pet> pets = petRepository.findAllById(petIds);
            for (Pet p : pets) p.setOwner(saved);
            if (saved.getPets() == null) saved.setPets(new ArrayList<>());
            for (Pet p : pets) if (!saved.getPets().contains(p)) saved.getPets().add(p);
        }
        return saved;
    }

    public List<Customer> findAll() { return customerRepository.findAll(); }

    public Customer findOwnerByPetId(long petId) {
        return petRepository.findById(petId).map(Pet::getOwner).orElse(null);
    }
}
