package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.repository.ScheduleRepository;
import com.udacity.jdnd.course3.critter.schedule.ScheduleDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final EmployeeRepository employeeRepository;
    private final PetRepository petRepository;

    public ScheduleService(ScheduleRepository scheduleRepository,
                           EmployeeRepository employeeRepository,
                           PetRepository petRepository) {
        this.scheduleRepository = scheduleRepository;
        this.employeeRepository = employeeRepository;
        this.petRepository = petRepository;
    }

    public Schedule save(ScheduleDTO dto) {
        Schedule s = new Schedule();
        s.setDate(dto.getDate());
        s.setActivities(dto.getActivities());
        Set<Employee> employees = new HashSet<>(employeeRepository.findAllById(dto.getEmployeeIds()));
        Set<Pet> pets = new HashSet<>(petRepository.findAllById(dto.getPetIds()));
        s.setEmployees(employees);
        s.setPets(pets);
        return scheduleRepository.save(s);
    }

    public List<Schedule> findAll() { return scheduleRepository.findAll(); }
    public List<Schedule> findForPet(long petId) { return scheduleRepository.findAllByPetsId(petId); }
    public List<Schedule> findForEmployee(long employeeId) { return scheduleRepository.findAllByEmployeesId(employeeId); }
    public List<Schedule> findForCustomer(long customerId) { return scheduleRepository.findAllByPetsOwnerId(customerId); }
}
