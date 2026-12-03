
package com.example.employee_management.service;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;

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

        if (employee.getSalary() == null || employee.getSalary() <= 0) {
            throw new IllegalArgumentException(
                "Salary must be greater than zero"
            );
        }

        if (employee.getEmail() != null &&
            repository.existsByEmail(employee.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        return repository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(int id) {

        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Employee not found with ID: " + id)
                );
    }

    // Update employee
    public Employee updateEmployee(int id, Employee newEmployee) {

        Employee employee = getEmployeeById(id);

        if (newEmployee.getSalary() == null ||
            newEmployee.getSalary() <= 0) {
            throw new IllegalArgumentException(
                "Salary must be greater than zero"
            );
        }

        if (newEmployee.getEmail() != null &&
            repository.existsByEmail(newEmployee.getEmail()) &&
            !newEmployee.getEmail().equals(employee.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        employee.setEmployeeName(newEmployee.getEmployeeName());
        employee.setEmail(newEmployee.getEmail());
        employee.setPhoneNumber(newEmployee.getPhoneNumber());
        employee.setDesignation(newEmployee.getDesignation());
        employee.setDepartment(newEmployee.getDepartment());
        employee.setSalary(newEmployee.getSalary());
        employee.setJoiningDate(newEmployee.getJoiningDate());
        employee.setEmploymentStatus(newEmployee.getEmploymentStatus());

        return repository.save(employee);
    }

    // Delete employee
    public void deleteEmployee(int id) {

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
    public List<Employee> getBySalary(Double amount) {

        if (amount == null || amount < 0) {
            throw new IllegalArgumentException(
                "Salary amount cannot be negative"
            );
        }

        return repository.findBySalaryGreaterThan(amount);
    }
}
