package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.service.CustomerService;
import com.udacity.jdnd.course3.critter.service.EmployeeService;
import com.udacity.jdnd.course3.critter.service.PetService;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user")
public class UserController {
    private final CustomerService customerService;
    private final EmployeeService employeeService;
    private final PetService petService;

    public UserController(CustomerService customerService, EmployeeService employeeService, PetService petService) {
        this.customerService = customerService;
        this.employeeService = employeeService;
        this.petService = petService;
    }

    /* -------- Customers -------- */

    @PostMapping("/customer")
    public CustomerDTO saveCustomer(@RequestBody CustomerDTO customerDTO) {
        Customer c = new Customer();
        c.setName(customerDTO.getName());
        c.setPhoneNumber(customerDTO.getPhoneNumber());
        c.setNotes(customerDTO.getNotes());
        Customer saved = customerService.save(c, customerDTO.getPetIds());
        return toCustomerDTO(saved);
    }

    @GetMapping("/customer")
    public List<CustomerDTO> getAllCustomers() {
        return customerService.findAll().stream().map(this::toCustomerDTO).collect(Collectors.toList());
    }

    @GetMapping("/customer/pet/{petId}")
    public CustomerDTO getOwnerByPet(@PathVariable long petId) {
        Customer owner = customerService.findOwnerByPetId(petId);
        return owner == null ? null : toCustomerDTO(owner);
    }

    /* -------- Employees -------- */

    @PostMapping("/employee")
    public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO employeeDTO) {
        Employee e = new Employee();
        e.setName(employeeDTO.getName());
        e.setSkills(employeeDTO.getSkills());
        e.setDaysAvailable(employeeDTO.getDaysAvailable());
        Employee saved = employeeService.save(e);
        return toEmployeeDTO(saved);
    }

    @GetMapping("/employee/{employeeId}")
    public EmployeeDTO getEmployee(@PathVariable long employeeId) {
        Employee e = employeeService.findById(employeeId);
        return e == null ? null : toEmployeeDTO(e);
    }

    @PutMapping("/employee/{employeeId}")
    public void setAvailability(@RequestBody Set<DayOfWeek> daysAvailable, @PathVariable long employeeId) {
        employeeService.setAvailability(employeeId, daysAvailable);
    }

    @GetMapping("/employee/availability")
    public List<EmployeeDTO> findEmployeesForService(@RequestBody EmployeeRequestDTO requestDTO) {
        return employeeService.findEmployeesForService(requestDTO).stream()
                .map(this::toEmployeeDTO).collect(Collectors.toList());
    }

    /* -------- Helpers -------- */

    private CustomerDTO toCustomerDTO(Customer c) {
        CustomerDTO dto = new CustomerDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setPhoneNumber(c.getPhoneNumber());
        dto.setNotes(c.getNotes());
        List<Long> petIds = c.getPets() == null ? List.of() :
                c.getPets().stream().map(Pet::getId).collect(Collectors.toList());
        dto.setPetIds(petIds);
        return dto;
    }

    private EmployeeDTO toEmployeeDTO(Employee e) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(e.getId());
        dto.setName(e.getName());
        dto.setSkills(e.getSkills());
        dto.setDaysAvailable(e.getDaysAvailable());
        return dto;
    }
}
