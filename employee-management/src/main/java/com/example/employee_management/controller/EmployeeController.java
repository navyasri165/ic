
package com.example.employee_management.controller;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.service.EmployeeService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // POST - Add employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return service.addEmployee(employee);
    }

    // GET - Get all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    // GET - Get employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return service.getEmployeeById(id);
    }

    // PUT - Update employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable int id,
            @RequestBody Employee employee) {

        return service.updateEmployee(id, employee);
    }

    // DELETE - Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {

        service.deleteEmployee(id);

        return "Employee deleted successfully";
    }

    // GET - Search by department
    @GetMapping("/department/{department}")
    public List<Employee> getByDepartment(
            @PathVariable String department) {

        return service.getByDepartment(department);
    }

    // GET - Search by designation
    @GetMapping("/designation/{designation}")
    public List<Employee> getByDesignation(
            @PathVariable String designation) {

        return service.getByDesignation(designation);
    }

    // GET - Search by salary
    @GetMapping("/salary/above/{amount}")
    public List<Employee> getBySalary(
            @PathVariable Double amount) {

        return service.getBySalary(amount);
    }
}
