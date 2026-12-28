package com.abhishek.Student_API;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentsController {

    @PostMapping("/student")
    public String addStudent(@RequestBody Student student) {
        return "Student Name: " + student.getName();
    }
}