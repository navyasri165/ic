
package com.example.employee_management.dao;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDao {

    private final EmployeeRepository repository;

    public EmployeeDao(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Add employee
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Get employee by ID
    public Optional<Employee> getEmployeeById(int id) {
        return repository.findById(id);
    }

    // Update employee
    public Employee updateEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Delete employee
    public void deleteEmployee(int id) {
        repository.deleteById(id);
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
    public List<Employee> getBySalary(Double salary) {
        return repository.findBySalaryGreaterThan(salary);
    }

    // Check duplicate email
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}
