
package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService Service;

    public StudentController(StudentService Service) {
        this.Service = Service;
    }

    // 1. Add student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return Service.addStudent(student);
    }

    // 2. Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // 3. Get student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return Service.getStudentById(id);
    }

    // 4. Update student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        return Service.updateStudent(id, student);
    }

    
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        Service.deleteStudent(id);
        return "Student deleted successfully";
    }

    
    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(
            @PathVariable String department) {

        return Service.getByDepartment(department);
    }

    // 7. Search by fee status
    @GetMapping("/fee-status/{status}")
    public List<Student> getByFeeStatus(
            @PathVariable String status) {

        return Service.getByFeeStatus(status);
    }
}