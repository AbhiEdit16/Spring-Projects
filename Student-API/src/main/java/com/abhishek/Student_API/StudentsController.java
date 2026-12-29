package com.abhishek.Student_API;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentsController {

    private final StudentService studentService;

    public StudentsController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
//    public String addStudent(@RequestBody StudentRequestDTO student) {
//
//        return studentService.addStudent(student);
//    }

    public ResponseEntity<String> addStudent(@RequestBody StudentRequestDTO student) {
        String message = studentService.addStudent(student);
        return ResponseEntity.status(201).body(message);

    }
}