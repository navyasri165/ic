package com.example.welcome1.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/college")
public class CollegeController {

    @GetMapping
    public String college() {
        return "Mother Teresa Institute of Engineering and Technology";
    }

    @GetMapping("/department")
    public String department() {
        return "Computer Science and Engineering";
    }

    @GetMapping("/course")
    public String course() {
        return "B.Tech - Computer Science and Engineering";
    }
}