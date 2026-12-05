package com.example.stdid.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
class StudentIdController {

    @GetMapping("/student/{id}")
    public String getStudentById(@PathVariable int id) {

        return "Student ID: " + id;
    }
}