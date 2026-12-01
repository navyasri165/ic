
package com.example.stdid.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
 class StudentController {

    // Task 3: Get complete student details
    @GetMapping("/student")
    public String getStudent() {
        return "Student ID: 101, Name: Ravi, Age: 20, Department: CSE";
    }

    // Task 3: Get student name
    @GetMapping("/student/name")
    public String getStudentName() {
        return "Ravi";
    }

    // Task 3: Get student department
    @GetMapping("/student/department")
    public String getStudentDepartment() {
        return "Computer Science and Engineering";
    }

    // Task 4: Search student using ID
    @GetMapping("/student/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Student ID: " + id;
    }
}
