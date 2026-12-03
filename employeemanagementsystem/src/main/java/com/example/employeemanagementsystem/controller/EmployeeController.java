package com.example.employee.controller;

import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // Add employee
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee addEmployee(
            @Valid @RequestBody Employee employee) {
        try {
            return service.addEmployee(employee);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    // Get all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        try {
            return service.getEmployeeById(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    // Update employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {
        try {
            return service.updateEmployee(id, employee);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    // Search by department
    @GetMapping("/department/{department}")
    public List<Employee> getByDepartment(
            @PathVariable String department) {
        return service.getByDepartment(department);
    }

    // Search by designation
    @GetMapping("/designation/{designation}")
    public List<Employee> getByDesignation(
            @PathVariable String designation) {
        return service.getByDesignation(designation);
    }

    // Search by salary
    @GetMapping("/salary/above/{amount}")
    public List<Employee> getSalaryAbove(
            @PathVariable double amount) {
        return service.getSalaryAbove(amount);
    }
}