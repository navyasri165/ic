package com.example.std.service;

import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Override
    public String getStudentDetails() {
        return "Student ID: 101, Name: Ravi, Age: 20, Department: CSE";
    }

    @Override
    public String getStudentName() {
        return "Ravi";
    }

    @Override
    public String getStudentDepartment() {
        return "Computer Science and Engineering";
    }
}