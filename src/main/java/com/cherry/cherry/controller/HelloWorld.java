package com.cherry.cherry.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class HelloWorld {

    @GetMapping("/")
    public String sayHello() {
        return "Hello World";
    }
    @PostMapping("/student")
    public String addStudent(@RequestBody Map<String, String> student) {
        return "Student created successfully: " + student;
    }

    @PutMapping("/student")
    public String updateStudent(@RequestBody Map<String, String> student) {
        return "Student updated successfully: " + student;
    }

    @PatchMapping("/student")
    public String updateStudentPartially(@RequestBody Map<String, String> student) {
        return "Student partially updated: " + student;
    }

    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student with ID " + id + " deleted successfully";
    }

}
