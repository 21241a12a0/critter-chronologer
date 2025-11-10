package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.user.EmployeeRequestDTO;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee save(Employee employee) { return employeeRepository.save(employee); }
    public Employee findById(long id) { return employeeRepository.findById(id).orElse(null); }

    public void setAvailability(long employeeId, Set<DayOfWeek> daysAvailable) {
        Employee e = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + employeeId));
        e.setDaysAvailable(daysAvailable);
        employeeRepository.save(e);
    }

    public List<Employee> findEmployeesForService(EmployeeRequestDTO request) {
        Set<DayOfWeek> day = Set.of(request.getDate().getDayOfWeek());
        return employeeRepository.findAll().stream()
                .filter(e -> e.getDaysAvailable() != null && e.getDaysAvailable().containsAll(day))
                .filter(e -> e.getSkills() != null && e.getSkills().containsAll(request.getSkills()))
                .collect(Collectors.toList());
    }

    public List<Employee> findAll() { return employeeRepository.findAll(); }
}
