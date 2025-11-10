package com.udacity.jdnd.course3.critter.util;

import com.udacity.jdnd.course3.critter.entity.*;
import com.udacity.jdnd.course3.critter.pet.PetDTO;
import com.udacity.jdnd.course3.critter.user.CustomerDTO;
import com.udacity.jdnd.course3.critter.user.EmployeeDTO;
import com.udacity.jdnd.course3.critter.schedule.ScheduleDTO;
import java.util.List;
import java.util.stream.Collectors;

public class Mapper {
    public static CustomerDTO toDTO(Customer c) {
        CustomerDTO d = new CustomerDTO();
        d.setId(c.getId());
        d.setName(c.getName());
        d.setPhoneNumber(c.getPhoneNumber());
        d.setNotes(c.getNotes());
        if (c.getPets()!=null) {
            d.setPetIds(c.getPets().stream().map(Pet::getId).collect(Collectors.toList()));
        }
        return d;
    }

    public static EmployeeDTO toDTO(Employee e) {
        EmployeeDTO d = new EmployeeDTO();
        d.setId(e.getId());
        d.setName(e.getName());
        d.setSkills(e.getSkills());
        d.setDaysAvailable(e.getDaysAvailable());
        return d;
    }

    public static PetDTO toDTO(Pet p) {
        PetDTO d = new PetDTO();
        d.setId(p.getId());
        d.setType(p.getType());
        d.setName(p.getName());
        d.setOwnerId(p.getOwner()!=null?p.getOwner().getId():0);
        d.setBirthDate(p.getBirthDate());
        d.setNotes(p.getNotes());
        return d;
    }

    public static ScheduleDTO toDTO(Schedule s) {
        ScheduleDTO d = new ScheduleDTO();
        d.setId(s.getId());
        d.setEmployeeIds(s.getEmployees().stream().map(Employee::getId).collect(Collectors.toList()));
        d.setPetIds(s.getPets().stream().map(Pet::getId).collect(Collectors.toList()));
        d.setDate(s.getDate());
        d.setActivities(s.getActivities());
        return d;
    }
}
