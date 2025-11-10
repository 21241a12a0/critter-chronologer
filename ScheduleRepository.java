package com.udacity.jdnd.course3.critter.repository;

import com.udacity.jdnd.course3.critter.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findAllByPetsId(Long petId);
    List<Schedule> findAllByEmployeesId(Long employeeId);
    List<Schedule> findAllByPetsOwnerId(Long customerId);
    List<Schedule> findAllByDate(LocalDate date);
}
