package com.example.std.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String getStudent() {
        return "Student ID: 101, Name: Ravi, Age: 20, Department: CSE";
    }

    @GetMapping("/student/name")
    public String getStudentName() {
        return "Ravi";
    }

    @GetMapping("/student/department")
    public String getStudentDepartment() {
        return "Computer Science and Engineering";
    }
}