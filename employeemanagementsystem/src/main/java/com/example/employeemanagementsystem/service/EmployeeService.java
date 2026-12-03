package com.example.employee.service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Add employee
    public Employee addEmployee(Employee employee) {

        if (employee.getEmail() != null &&
            repository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (employee.getSalary() <= 0) {
            throw new RuntimeException("Salary must be greater than zero");
        }

        return repository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Employee not found"));
    }

    // Update employee
    public Employee updateEmployee(Long id, Employee employee) {

        Employee oldEmployee = getEmployeeById(id);

        if (employee.getEmail() != null &&
            !employee.getEmail().equals(oldEmployee.getEmail()) &&
            repository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (employee.getSalary() <= 0) {
            throw new RuntimeException("Salary must be greater than zero");
        }

        oldEmployee.setEmployeeName(employee.getEmployeeName());
        oldEmployee.setEmail(employee.getEmail());
        oldEmployee.setPhoneNumber(employee.getPhoneNumber());
        oldEmployee.setDesignation(employee.getDesignation());
        oldEmployee.setDepartment(employee.getDepartment());
        oldEmployee.setSalary(employee.getSalary());
        oldEmployee.setJoiningDate(employee.getJoiningDate());
        oldEmployee.setEmploymentStatus(employee.getEmploymentStatus());

        return repository.save(oldEmployee);
    }

    // Delete employee
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        repository.delete(employee);
    }

    // Search by department
    public List<Employee> getByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    // Search by designation
    public List<Employee> getByDesignation(String designation) {
        return repository.findByDesignation(designation);
    }

    // Search by salary
    public List<Employee> getSalaryAbove(double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }
}