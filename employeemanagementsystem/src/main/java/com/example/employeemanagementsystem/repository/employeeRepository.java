package com.example.employee.repository;

import com.example.employee.entity.Employee;
import com.example.employee.entity.employee;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    List<Employee> findByDepartment(String department);

    List<Employee> findByDesignation(String designation);

    List<Employee> findBySalaryGreaterThan(double amount);
}