package com.abhishek.Student_API;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public String getStudentById(@PathVariable long id){
        return "Student Id: " +id;
    }
}
